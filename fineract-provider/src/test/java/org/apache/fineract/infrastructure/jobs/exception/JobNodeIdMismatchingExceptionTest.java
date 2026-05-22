package org.apache.fineract.infrastructure.jobs.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobNodeIdMismatchingExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JobNodeIdMismatchingException obj = new JobNodeIdMismatchingException(null, null);
        assertNotNull(obj);
    }
}