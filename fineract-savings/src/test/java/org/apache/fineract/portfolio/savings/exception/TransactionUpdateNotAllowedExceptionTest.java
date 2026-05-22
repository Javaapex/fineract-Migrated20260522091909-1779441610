package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransactionUpdateNotAllowedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TransactionUpdateNotAllowedException obj = new TransactionUpdateNotAllowedException(null, null);
        assertNotNull(obj);
    }
}