package org.apache.fineract.infrastructure.jobs.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobInProcessExecutionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JobInProcessExecution obj = new JobInProcessExecution(null);
        assertNotNull(obj);
    }
}