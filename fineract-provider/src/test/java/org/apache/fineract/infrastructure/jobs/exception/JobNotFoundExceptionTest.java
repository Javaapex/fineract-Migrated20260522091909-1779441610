package org.apache.fineract.infrastructure.jobs.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JobNotFoundException obj = new JobNotFoundException(null);
        assertNotNull(obj);
    }
}