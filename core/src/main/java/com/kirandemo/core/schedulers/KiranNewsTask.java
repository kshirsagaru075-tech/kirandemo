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

@Component(service = Runnable.class, immediate = true)
@Designate(ocd = KiranNewsTask.Config.class)
public class KiranNewsTask implements Runnable {

    private static final Logger LOG = LoggerFactory.getLogger(KiranNewsTask.class);
    private static final String SCHEDULER_NAME = "kirandemo-news-task";

    @ObjectClassDefinition(
            name = "Kirandemo News Task",
            description = "Scheduled task for news updates in kirandemo"
    )
    public @interface Config {

        @AttributeDefinition(
                name = "News Cron Expression",
                description = "Cron schedule for news task"
        )
        String newsCronExpression() default "0 */5 * * * ?";

        @AttributeDefinition(
                name = "News Topic",
                description = "Topic or feed name for scheduled news run"
        )
        String newsTopic() default "AEM Cloud News";
    }

    @Reference
    private Scheduler scheduler;

    private String newsCronExpression;
    private String newsTopic;

    @Activate
    protected void activate(Config config) {
        this.newsCronExpression = config.newsCronExpression();
        this.newsTopic = config.newsTopic();

        if (scheduler != null) {
            ScheduleOptions options = scheduler.EXPR(newsCronExpression);
            options.name(SCHEDULER_NAME);
            options.canRunConcurrently(false);
            scheduler.schedule(this, options);
            LOG.info("Registered news scheduler [{}] for topic [{}]", SCHEDULER_NAME, newsTopic);
        }
    }

    @Deactivate
    protected void deactivate() {
        if (scheduler != null) {
            scheduler.unschedule(SCHEDULER_NAME);
            LOG.info("Unregistered news scheduler [{}]", SCHEDULER_NAME);
        }
    }

    @Override
    public void run() {
        LOG.info("Executing KiranNewsTask for topic [{}] with cron [{}]", newsTopic, newsCronExpression);
    }
}
