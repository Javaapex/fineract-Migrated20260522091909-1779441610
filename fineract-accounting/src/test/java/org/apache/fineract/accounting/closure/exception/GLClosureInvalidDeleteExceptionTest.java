package org.apache.fineract.accounting.closure.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLClosureInvalidDeleteExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GLClosureInvalidDeleteException obj = new GLClosureInvalidDeleteException(null, null, null);
        assertNotNull(obj);
    }
}