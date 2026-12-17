package com.kirandemo.core.schedulers;

import org.apache.sling.commons.scheduler.Job;
import org.apache.sling.commons.scheduler.JobContext;
import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.apache.sling.commons.scheduler.Scheduler;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.Designate;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Component(service = Job.class, immediate = true)
@Designate(ocd = KiranMultiRegionJobScheduler.Config.class)
public class KiranMultiRegionJobScheduler implements Job {

    private static final Logger LOG = LoggerFactory.getLogger(KiranMultiRegionJobScheduler.class);

    private static final String JOB_NAME_IN = "kiran-job-in";
    private static final String JOB_NAME_DE = "kiran-job-de";
    private static final String JOB_NAME_US = "kiran-job-us";

    @ObjectClassDefinition(
            name = "Kirandemo - Multi Region Job Scheduler",
            description = "Schedules multiple jobs with region-specific config using Sling Job interface"
    )
    public @interface Config {

        @AttributeDefinition(name = "India Cron", description = "Cron expression for India job")
        String india_cron() default "0 0 0 * * ?";

        @AttributeDefinition(name = "Germany Cron", description = "Cron expression for Germany job")
        String germany_cron() default "0 30 4 * * ?";

        @AttributeDefinition(name = "US Cron", description = "Cron expression for US job")
        String us_cron() default "0 30 13 * * ?";
    }

    @Reference
    private Scheduler scheduler;

    @Activate
    @Modified
    protected void activateOrModified(Config config) {
        unscheduleAllJobs();
        scheduleRegionJob(JOB_NAME_IN, config.india_cron(), "IN", "https://example.in/data");
        scheduleRegionJob(JOB_NAME_DE, config.germany_cron(), "DE", "https://example.de/data");
        scheduleRegionJob(JOB_NAME_US, config.us_cron(), "US", "https://example.us/data");
    }

    private void scheduleRegionJob(String jobName, String cronExpr, String country, String endpointUrl) {
        if (scheduler == null) {
            LOG.warn("Scheduler service unavailable; skipping job [{}]", jobName);
            return;
        }

        ScheduleOptions options = scheduler.EXPR(cronExpr);
        if (options == null) {
            LOG.warn("ScheduleOptions is null for job [{}]; skipping schedule", jobName);
            return;
        }

        Map<String, Serializable> jobConfig = new HashMap<>();
        jobConfig.put("country", country);
        jobConfig.put("endpointUrl", endpointUrl);

        options.name(jobName);
        options.canRunConcurrently(false);
        options.config(jobConfig);

        scheduler.schedule(this, options);
        LOG.info("Scheduled job [{}] with cron [{}] for country [{}]", jobName, cronExpr, country);
    }

    @Override
    public void execute(JobContext context) {
        if (context == null || context.getConfiguration() == null) {
            LOG.warn("JobContext or configuration is null");
            return;
        }

        Map<String, Serializable> configMap = context.getConfiguration();
        String country = String.valueOf(configMap.get("country"));
        String endpointUrl = String.valueOf(configMap.get("endpointUrl"));

        LOG.info("Executing job [{}] for country [{}] with URL [{}]",
                context.getName(), country, endpointUrl);
    }

    @Deactivate
    protected void deactivate() {
        unscheduleAllJobs();
    }

    private void unscheduleAllJobs() {
        if (scheduler != null) {
            scheduler.unschedule(JOB_NAME_IN);
            scheduler.unschedule(JOB_NAME_DE);
            scheduler.unschedule(JOB_NAME_US);
        }
    }
}