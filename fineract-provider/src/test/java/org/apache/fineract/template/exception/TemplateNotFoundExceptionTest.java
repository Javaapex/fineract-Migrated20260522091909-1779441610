package org.apache.fineract.template.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TemplateNotFoundException obj = new TemplateNotFoundException(null);
        assertNotNull(obj);
    }
}