package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCapitalizedIncomeBalanceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanCapitalizedIncomeBalance obj = new LoanCapitalizedIncomeBalance();
        assertNotNull(obj);
    }
}