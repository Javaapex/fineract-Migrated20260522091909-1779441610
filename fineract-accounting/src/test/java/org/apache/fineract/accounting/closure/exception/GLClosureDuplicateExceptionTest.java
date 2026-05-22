package org.apache.fineract.accounting.closure.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLClosureDuplicateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GLClosureDuplicateException obj = new GLClosureDuplicateException(null, null);
        assertNotNull(obj);
    }
}