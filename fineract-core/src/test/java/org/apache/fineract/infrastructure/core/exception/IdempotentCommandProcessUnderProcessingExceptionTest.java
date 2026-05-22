package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IdempotentCommandProcessUnderProcessingExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        IdempotentCommandProcessUnderProcessingException obj = new IdempotentCommandProcessUnderProcessingException(null, "test");
        assertNotNull(obj);
    }
}