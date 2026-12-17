package com.kirandemo.core.schedulers;

import io.wcm.testing.mock.aem.junit5.AemContext;
import io.wcm.testing.mock.aem.junit5.AemContextExtension;
import org.apache.sling.commons.scheduler.JobContext;
import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.apache.sling.commons.scheduler.Scheduler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

@ExtendWith({AemContextExtension.class, MockitoExtension.class})
class KiranMultiRegionJobSchedulerTest {

    private final AemContext context = new AemContext();

    @Mock
    private Scheduler scheduler;

    @Mock
    private ScheduleOptions scheduleOptions;

    @Mock
    private JobContext jobContext;

    @Test
    void testExecuteJobWithContext() {
        lenient().when(scheduler.EXPR(anyString())).thenReturn(scheduleOptions);
        lenient().when(scheduleOptions.name(anyString())).thenReturn(scheduleOptions);
        lenient().when(scheduleOptions.canRunConcurrently(any(Boolean.class))).thenReturn(scheduleOptions);
        lenient().when(scheduleOptions.config(any())).thenReturn(scheduleOptions);

        context.registerService(Scheduler.class, scheduler);
        KiranMultiRegionJobScheduler fixture =
                context.registerInjectActivateService(new KiranMultiRegionJobScheduler());

        Map<String, Serializable> jobConfig = new HashMap<>();
        jobConfig.put("country", "IN");
        jobConfig.put("endpointUrl", "https://example.in/data");

        when(jobContext.getName()).thenReturn("kiran-job-in");
        when(jobContext.getConfiguration()).thenReturn(jobConfig);

        assertDoesNotThrow(() -> fixture.execute(jobContext));
    }
}