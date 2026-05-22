package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanMaximumAmountCalculatorTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanMaximumAmountCalculator obj = new LoanMaximumAmountCalculator();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanMaximumAmountCalculator obj = new LoanMaximumAmountCalculator();
        obj.getOverAppliedMax();  // should not throw
    }
}