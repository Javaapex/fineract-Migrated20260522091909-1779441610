package org.apache.fineract.infrastructure.core.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaskExecutorConstantTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(TaskExecutorConstant.class);
        assertNotNull(TaskExecutorConstant.DEFAULT_TASK_EXECUTOR_BEAN_NAME);
        assertNotNull(TaskExecutorConstant.CONFIGURABLE_TASK_EXECUTOR_BEAN_NAME);
        assertNotNull(TaskExecutorConstant.EVENT_TASK_EXECUTOR_BEAN_NAME);
        assertNotNull(TaskExecutorConstant.LOAN_COB_CATCH_UP_TASK_EXECUTOR_BEAN_NAME);
        assertNotNull(TaskExecutorConstant.WORKING_CAPITAL_LOAN_COB_CATCH_UP_TASK_EXECUTOR_BEAN_NAME);
    }
}