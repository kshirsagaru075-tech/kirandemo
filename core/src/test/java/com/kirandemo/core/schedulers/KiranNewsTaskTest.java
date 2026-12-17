package com.kirandemo.core.schedulers;

import io.wcm.testing.mock.aem.junit5.AemContext;
import io.wcm.testing.mock.aem.junit5.AemContextExtension;
import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.apache.sling.commons.scheduler.Scheduler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith({AemContextExtension.class, MockitoExtension.class})
class KiranNewsTaskTest {

    private final AemContext context = new AemContext();

    @Mock
    private Scheduler scheduler;

    @Test
    void testNewsTaskActivateAndRun() {
        ScheduleOptions options = mock(ScheduleOptions.class);
        when(scheduler.EXPR(anyString())).thenReturn(options);

        context.registerService(Scheduler.class, scheduler);

        Map<String, Object> props = new HashMap<>();
        props.put("newsCronExpression", "0 */5 * * * ?");
        props.put("newsTopic", "AEM Cloud News");

        KiranNewsTask newsTask = context.registerInjectActivateService(new KiranNewsTask(), props);
        newsTask.run();

        verify(scheduler).EXPR("0 */5 * * * ?");
        verify(options).name("kirandemo-news-task");
        verify(options).canRunConcurrently(false);
        verify(scheduler).schedule(any(Runnable.class), any(ScheduleOptions.class));
    }
}