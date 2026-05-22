package org.apache.fineract.accounting.glaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountInvalidUpdateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GLAccountInvalidUpdateException obj = new GLAccountInvalidUpdateException(null, null);
        assertNotNull(obj);
    }
}