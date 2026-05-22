package org.apache.fineract.infrastructure.codes.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CodeNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CodeNotFoundException obj = new CodeNotFoundException(null);
        assertNotNull(obj);
    }
}