package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IdempotentCommandProcessSucceedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        IdempotentCommandProcessSucceedException obj = new IdempotentCommandProcessSucceedException(null, "test", null);
        assertNotNull(obj);
        obj.getStatusCode();
    }
}