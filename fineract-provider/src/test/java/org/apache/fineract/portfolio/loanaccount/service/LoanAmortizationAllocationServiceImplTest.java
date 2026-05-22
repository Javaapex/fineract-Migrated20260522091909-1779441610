package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAmortizationAllocationServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanAmortizationAllocationServiceImpl obj = new LoanAmortizationAllocationServiceImpl();
        assertNotNull(obj);
        obj.setAmortizationTransactionDataAndSaveAmortizationAllocationMapping(null);
    }
}