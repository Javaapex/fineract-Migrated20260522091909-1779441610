package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidRefundDateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidRefundDateException obj = new InvalidRefundDateException(null);
        assertNotNull(obj);
    }
}