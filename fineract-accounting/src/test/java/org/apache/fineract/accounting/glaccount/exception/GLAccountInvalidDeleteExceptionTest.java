package org.apache.fineract.accounting.glaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountInvalidDeleteExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GLAccountInvalidDeleteException obj = new GLAccountInvalidDeleteException(null, null);
        assertNotNull(obj);
    }
}