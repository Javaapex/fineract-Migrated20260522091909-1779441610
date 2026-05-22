package org.apache.fineract.infrastructure.jobs.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchedulerJobApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SchedulerJobApiConstants.class);
        assertNotNull(SchedulerJobApiConstants.JOB_RESOURCE_NAME);
        assertNotNull(SchedulerJobApiConstants.SCHEDULER_RESOURCE_NAME);
        assertNotNull(SchedulerJobApiConstants.jobIdentifierParamName);
        assertNotNull(SchedulerJobApiConstants.displayNameParamName);
        assertNotNull(SchedulerJobApiConstants.nextRunTimeParamName);
        assertNotNull(SchedulerJobApiConstants.initializingErrorParamName);
        assertNotNull(SchedulerJobApiConstants.jobActiveStatusParamName);
        assertNotNull(SchedulerJobApiConstants.currentlyRunningParamName);
        assertNotNull(SchedulerJobApiConstants.lastRunHistoryObjParamName);
        assertNotNull(SchedulerJobApiConstants.versionParamName);
        assertNotNull(SchedulerJobApiConstants.jobRunStartTimeParamName);
        assertNotNull(SchedulerJobApiConstants.jobRunEndTimeParamName);
        assertNotNull(SchedulerJobApiConstants.statusParamName);
        assertNotNull(SchedulerJobApiConstants.jobRunErrorMessageParamName);
        assertNotNull(SchedulerJobApiConstants.triggerTypeParamName);
        assertNotNull(SchedulerJobApiConstants.jobRunErrorLogParamName);
        assertNotNull(SchedulerJobApiConstants.cronExpressionParamName);
        assertNotNull(SchedulerJobApiConstants.schedulerStatusParamName);
        assertNotNull(SchedulerJobApiConstants.COMMAND_EXECUTE_JOB);
        assertNotNull(SchedulerJobApiConstants.COMMAND_STOP_SCHEDULER);
    }
}