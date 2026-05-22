package org.apache.fineract.accounting.glaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountDisableExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GLAccountDisableException obj = new GLAccountDisableException();
        assertNotNull(obj);
    }
}