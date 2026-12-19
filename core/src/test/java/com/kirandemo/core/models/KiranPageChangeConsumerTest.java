package com.kirandemo.core.models;

import org.apache.sling.event.jobs.Job;
import org.apache.sling.event.jobs.consumer.JobConsumer.JobResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class KiranPageChangeConsumerTest {

    private final KiranPageChangeConsumer consumer = new KiranPageChangeConsumer();

    @Test
    void shouldReturnOkWhenPathIsPresent() {
        Job job = mock(Job.class);
        when(job.getProperty("path", String.class)).thenReturn("/content/kirandemo/en/home");
        when(job.getProperty("type", String.class)).thenReturn("ADDED");

        JobResult result = consumer.process(job);

        assertEquals(JobResult.OK, result);
    }

    @Test
    void shouldReturnFailedWhenPathIsMissing() {
        Job job = mock(Job.class);
        when(job.getProperty("path", String.class)).thenReturn("");

        JobResult result = consumer.process(job);

        assertEquals(JobResult.FAILED, result);
    }
}