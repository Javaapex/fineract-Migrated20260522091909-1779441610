package org.apache.fineract.template.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateTypeInvalidExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TemplateTypeInvalidException obj = new TemplateTypeInvalidException(null);
        assertNotNull(obj);
    }
}