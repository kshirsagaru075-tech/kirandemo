package com.kirandemo.core.workflow;

import com.adobe.granite.workflow.WorkflowException;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.exec.WorkflowData;
import com.adobe.granite.workflow.metadata.MetaDataMap;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class KiranWorkflowProcessTest {

    private final KiranWorkflowProcess process = new KiranWorkflowProcess();

    @Mock
    private WorkItem workItem;

    @Mock
    private WorkflowSession workflowSession;

    @Mock
    private WorkflowData workflowData;

    @Test
    void shouldStorePayloadAndProcessArgsInMetadata() throws Exception {
        MetaDataMap workflowMeta = new SimpleMetaDataMap(new HashMap<>());
        MetaDataMap stepArgs = new SimpleMetaDataMap(
                Map.of(KiranWorkflowProcess.PROCESS_ARGS_KEY, "approver1:kiran")
        );

        when(workItem.getWorkflowData()).thenReturn(workflowData);
        when(workflowData.getPayload()).thenReturn("/content/kirandemo/en/home");
        when(workflowData.getMetaDataMap()).thenReturn(workflowMeta);

        process.execute(workItem, workflowSession, stepArgs);

        assertEquals("/content/kirandemo/en/home", workflowMeta.get(KiranWorkflowProcess.META_PAYLOAD_PATH_KEY));
        assertEquals("approver1:kiran", workflowMeta.get(KiranWorkflowProcess.META_PROCESS_ARGS_KEY));
    }

    @Test
    void shouldThrowExceptionWhenWorkItemIsNull() {
        assertThrows(WorkflowException.class, () -> process.execute(null, workflowSession, null));
    }

    private static final class SimpleMetaDataMap extends HashMap<String, Object> implements MetaDataMap {
        SimpleMetaDataMap(Map<String, Object> initial) {
            super(initial);
        }

        @Override
        public <T> T get(String name, Class<T> type) {
            Object val = get(name);
            return type.isInstance(val) ? type.cast(val) : null;
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T> T get(String name, T defaultValue) {
            Object val = get(name);
            return val != null ? (T) val : defaultValue;
        }
    }
}