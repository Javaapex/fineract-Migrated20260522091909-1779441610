package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InsufficientAccountBalanceExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InsufficientAccountBalanceException obj = new InsufficientAccountBalanceException(null, null, null, null);
        assertNotNull(obj);
    }
}