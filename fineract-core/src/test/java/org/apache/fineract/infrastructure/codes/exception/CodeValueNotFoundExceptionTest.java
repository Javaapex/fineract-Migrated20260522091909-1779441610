package org.apache.fineract.infrastructure.codes.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CodeValueNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CodeValueNotFoundException obj = new CodeValueNotFoundException(null);
        assertNotNull(obj);
    }
}