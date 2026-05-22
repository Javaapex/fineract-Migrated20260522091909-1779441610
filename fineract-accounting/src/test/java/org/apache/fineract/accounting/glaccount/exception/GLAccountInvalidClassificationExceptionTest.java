package org.apache.fineract.accounting.glaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountInvalidClassificationExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GLAccountInvalidClassificationException obj = new GLAccountInvalidClassificationException(null);
        assertNotNull(obj);
    }
}