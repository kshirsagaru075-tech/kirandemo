package com.kirandemo.core.workflow;

import com.adobe.granite.workflow.WorkflowException;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.exec.WorkflowData;
import com.adobe.granite.workflow.exec.WorkflowProcess;
import com.adobe.granite.workflow.metadata.MetaDataMap;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(
        service = WorkflowProcess.class,
        property = {
                "process.label=Kiran Demo Workflow Process"
        }
)
public class KiranWorkflowProcess implements WorkflowProcess {

    private static final Logger LOG = LoggerFactory.getLogger(KiranWorkflowProcess.class);

    public static final String PROCESS_ARGS_KEY = "PROCESS_ARGS";
    public static final String META_PROCESS_ARGS_KEY = "kirandemo.processArgs";
    public static final String META_PAYLOAD_PATH_KEY = "kirandemo.payloadPath";

    @Override
    public void execute(WorkItem workItem, WorkflowSession workflowSession, MetaDataMap args)
            throws WorkflowException {
        if (workItem == null) {
            throw new WorkflowException("WorkItem cannot be null");
        }

        WorkflowData workflowData = workItem.getWorkflowData();
        String payloadPath = extractPayloadPath(workflowData);
        if (payloadPath.isBlank()) {
            LOG.warn("Skipping KiranWorkflowProcess: payload is empty");
            return;
        }

        String processArgs = args != null ? args.get(PROCESS_ARGS_KEY, "") : "";
        MetaDataMap workflowMeta = workflowData != null ? workflowData.getMetaDataMap() : null;
        if (workflowMeta != null) {
            workflowMeta.put(META_PAYLOAD_PATH_KEY, payloadPath);
            if (!processArgs.isBlank()) {
                workflowMeta.put(META_PROCESS_ARGS_KEY, processArgs);
            }
        }

        LOG.info("KiranWorkflowProcess executed | payload={} | args={}", payloadPath, processArgs);
    }

    private String extractPayloadPath(WorkflowData workflowData) {
        if (workflowData == null || workflowData.getPayload() == null) {
            return "";
        }
        return workflowData.getPayload().toString().trim();
    }
}