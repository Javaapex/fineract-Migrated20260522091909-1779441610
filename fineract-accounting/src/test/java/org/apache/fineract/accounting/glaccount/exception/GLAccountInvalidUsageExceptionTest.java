package org.apache.fineract.accounting.glaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountInvalidUsageExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GLAccountInvalidUsageException obj = new GLAccountInvalidUsageException(null);
        assertNotNull(obj);
    }
}