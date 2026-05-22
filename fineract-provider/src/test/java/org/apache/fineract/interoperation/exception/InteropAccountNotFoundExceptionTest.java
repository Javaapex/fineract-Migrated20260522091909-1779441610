package org.apache.fineract.interoperation.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropAccountNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropAccountNotFoundException obj = new InteropAccountNotFoundException(null, null, "test");
        assertNotNull(obj);
    }
}