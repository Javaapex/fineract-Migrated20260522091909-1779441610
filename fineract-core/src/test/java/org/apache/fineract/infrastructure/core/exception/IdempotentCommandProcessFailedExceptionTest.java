package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IdempotentCommandProcessFailedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        IdempotentCommandProcessFailedException obj = new IdempotentCommandProcessFailedException(null, "test", null);
        assertNotNull(obj);
        obj.getStatusCode();
    }
}