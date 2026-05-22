package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionBalanceWithLoanIdTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanTransactionBalanceWithLoanId obj = new LoanTransactionBalanceWithLoanId(null, true, true, java.math.BigDecimal.ONE, 1L);
        assertNotNull(obj);
    }
}