package com.kirandemo.core.schedulers;

import io.wcm.testing.mock.aem.junit5.AemContext;
import io.wcm.testing.mock.aem.junit5.AemContextExtension;
import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.apache.sling.commons.scheduler.Scheduler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith({AemContextExtension.class, MockitoExtension.class})
class KiranScheduledTaskTest {

    private final AemContext context = new AemContext();

    @Mock
    private Scheduler scheduler;

    @Test
    void testCronScheduleActivateAndRun() {
        ScheduleOptions options = mock(ScheduleOptions.class);
        when(scheduler.EXPR(anyString())).thenReturn(options);

        context.registerService(Scheduler.class, scheduler);

        Map<String, Object> props = new HashMap<>();
        props.put("cronExpression", "0 * * * * ?");
        props.put("canRunConcurrently", false);
        props.put("initialDelayMs", 0L);

        KiranScheduledTask task = context.registerInjectActivateService(new KiranScheduledTask(), props);
        task.run();

        verify(scheduler).EXPR("0 * * * * ?");
        verify(options).name("kirandemo-scheduled-task");
        verify(options).canRunConcurrently(false);
        verify(scheduler).schedule(any(Runnable.class), any(ScheduleOptions.class));
    }

    @Test
    void testInitialDelayScheduleActivate() {
        ScheduleOptions options = mock(ScheduleOptions.class);
        when(scheduler.AT(any(Date.class))).thenReturn(options);

        context.registerService(Scheduler.class, scheduler);

        Map<String, Object> props = new HashMap<>();
        props.put("cronExpression", "0 * * * * ?");
        props.put("canRunConcurrently", true);
        props.put("initialDelayMs", 2000L);

        context.registerInjectActivateService(new KiranScheduledTask(), props);

        verify(scheduler).AT(any(Date.class));
        verify(options).name("kirandemo-scheduled-task");
        verify(options).canRunConcurrently(true);
        verify(scheduler).schedule(any(Runnable.class), any(ScheduleOptions.class));
    }
}