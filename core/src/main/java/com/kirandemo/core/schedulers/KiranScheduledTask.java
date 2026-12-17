package com.kirandemo.core.schedulers;

import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.apache.sling.commons.scheduler.Scheduler;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.Designate;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Date;

@Component(service = Runnable.class, immediate = true)
@Designate(ocd = KiranScheduledTask.Config.class)
public class KiranScheduledTask implements Runnable {

    private static final Logger LOG = LoggerFactory.getLogger(KiranScheduledTask.class);
    private static final String SCHEDULER_NAME = "kirandemo-scheduled-task";

    @ObjectClassDefinition(
            name = "Kirandemo Scheduled Task",
            description = "Sling Scheduler configuration for cron and initial execution options"
    )
    public @interface Config {

        @AttributeDefinition(
                name = "Cron Expression",
                description = "Cron schedule for task execution"
        )
        String cronExpression() default "0 * * * * ?";

        @AttributeDefinition(
                name = "Concurrent Execution",
                description = "Allow concurrent execution of scheduled job"
        )
        boolean canRunConcurrently() default false;

        @AttributeDefinition(
                name = "Initial Execution Delay (ms)",
                description = "Initial delay in milliseconds before execution using AT (0 uses cron EXPR)"
        )
        long initialDelayMs() default 0L;
    }

    @Reference
    private Scheduler scheduler;

    private String cronExpression;
    private boolean canRunConcurrently;
    private long initialDelayMs;

    @Activate
    protected void activate(Config config) {
        this.cronExpression = config.cronExpression();
        this.canRunConcurrently = config.canRunConcurrently();
        this.initialDelayMs = config.initialDelayMs();
        registerSchedule();
    }

    @Deactivate
    protected void deactivate() {
        unregisterSchedule();
    }

    private void registerSchedule() {
        if (scheduler == null) {
            return;
        }

        ScheduleOptions options = (initialDelayMs > 0L)
                ? scheduler.AT(new Date(System.currentTimeMillis() + initialDelayMs))
                : scheduler.EXPR(cronExpression);

        options.name(SCHEDULER_NAME);
        options.canRunConcurrently(canRunConcurrently);

        scheduler.schedule(this, options);
        LOG.info("Registered scheduler [{}] with cron [{}]", SCHEDULER_NAME, cronExpression);
    }

    private void unregisterSchedule() {
        if (scheduler != null) {
            scheduler.unschedule(SCHEDULER_NAME);
            LOG.info("Unregistered scheduler [{}]", SCHEDULER_NAME);
        }
    }

    @Override
    public void run() {
        LOG.info("Executing KiranScheduledTask in kirandemo with cron [{}]", cronExpression);
    }
}