package org.apache.fineract.infrastructure.hooks.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookTemplateNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        HookTemplateNotFoundException obj = new HookTemplateNotFoundException(null);
        assertNotNull(obj);
    }
}