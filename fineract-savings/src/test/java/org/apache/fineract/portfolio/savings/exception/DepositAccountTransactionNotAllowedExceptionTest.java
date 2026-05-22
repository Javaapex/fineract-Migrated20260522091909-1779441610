package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountTransactionNotAllowedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DepositAccountTransactionNotAllowedException obj = new DepositAccountTransactionNotAllowedException(null, null, null);
        assertNotNull(obj);
    }
}