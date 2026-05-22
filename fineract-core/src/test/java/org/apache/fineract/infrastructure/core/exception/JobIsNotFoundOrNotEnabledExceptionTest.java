package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobIsNotFoundOrNotEnabledExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JobIsNotFoundOrNotEnabledException obj = new JobIsNotFoundOrNotEnabledException(null, "test");
        assertNotNull(obj);
    }
}