package org.apache.fineract.accounting.closure.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLClosureNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GLClosureNotFoundException obj = new GLClosureNotFoundException(null);
        assertNotNull(obj);
    }
}