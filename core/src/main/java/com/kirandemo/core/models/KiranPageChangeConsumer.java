package com.kirandemo.core.models;

import org.apache.sling.event.jobs.Job;
import org.apache.sling.event.jobs.consumer.JobConsumer;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(
        service = JobConsumer.class,
        property = {
                JobConsumer.PROPERTY_TOPICS + "=" + KiranPageChangeListener.TOPIC
        }
)
public class KiranPageChangeConsumer implements JobConsumer {

    private static final Logger LOG = LoggerFactory.getLogger(KiranPageChangeConsumer.class);

    @Override
    public JobResult process(Job job) {
        String path = job.getProperty("path", String.class);
        String type = job.getProperty("type", String.class);

        if (path == null || path.isBlank()) {
            LOG.warn("Job skipped because path is empty");
            return JobResult.FAILED;
        }

        LOG.info("Processing event job -> type: {}, path: {}", type, path);
        return JobResult.OK;
    }
}