package org.apache.fineract.interoperation.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropAccountTransactionNotAllowedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropAccountTransactionNotAllowedException obj = new InteropAccountTransactionNotAllowedException(null);
        assertNotNull(obj);
    }
}