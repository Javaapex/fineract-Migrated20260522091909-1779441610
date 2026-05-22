package org.apache.fineract.infrastructure.hooks.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        HookNotFoundException obj = new HookNotFoundException(null);
        assertNotNull(obj);
    }
}