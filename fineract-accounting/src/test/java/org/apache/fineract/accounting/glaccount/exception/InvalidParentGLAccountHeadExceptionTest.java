package org.apache.fineract.accounting.glaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidParentGLAccountHeadExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidParentGLAccountHeadException obj = new InvalidParentGLAccountHeadException(null, null);
        assertNotNull(obj);
    }
}