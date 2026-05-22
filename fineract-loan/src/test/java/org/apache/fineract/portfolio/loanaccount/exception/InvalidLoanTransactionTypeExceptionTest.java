package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidLoanTransactionTypeExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidLoanTransactionTypeException obj = new InvalidLoanTransactionTypeException(null, null, null, null);
        assertNotNull(obj);
    }
}