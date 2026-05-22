package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCapitalizedIncomeAmortizationProcessingServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanCapitalizedIncomeAmortizationProcessingServiceImpl obj = new LoanCapitalizedIncomeAmortizationProcessingServiceImpl();
        assertNotNull(obj);
    }
}