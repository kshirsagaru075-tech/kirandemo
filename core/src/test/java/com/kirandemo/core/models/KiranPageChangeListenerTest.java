package com.kirandemo.core.models;

import org.apache.sling.api.resource.observation.ResourceChange;
import org.apache.sling.api.resource.observation.ResourceChange.ChangeType;
import org.apache.sling.event.jobs.JobManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class KiranPageChangeListenerTest {

    @Mock
    private JobManager jobManager;

    @InjectMocks
    private KiranPageChangeListener listener;

    @Test
    void shouldAddJobOnResourceChange() {
        ResourceChange change = new ResourceChange(ChangeType.ADDED, "/content/kirandemo/en/home", false);

        listener.onChange(List.of(change));

        verify(jobManager).addJob(
                eq(KiranPageChangeListener.TOPIC),
                argThat((Map<String, Object> props) ->
                        "/content/kirandemo/en/home".equals(props.get("path")) &&
                                "ADDED".equals(props.get("type"))
                )
        );
    }
}