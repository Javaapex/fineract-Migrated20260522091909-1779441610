package org.apache.fineract.infrastructure.jobs.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobExecutionExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JobExecutionException obj = new JobExecutionException("test", new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}