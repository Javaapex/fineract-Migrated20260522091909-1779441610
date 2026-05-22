package org.apache.fineract.template.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateForbiddenExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TemplateForbiddenException obj = new TemplateForbiddenException(null);
        assertNotNull(obj);
    }
}