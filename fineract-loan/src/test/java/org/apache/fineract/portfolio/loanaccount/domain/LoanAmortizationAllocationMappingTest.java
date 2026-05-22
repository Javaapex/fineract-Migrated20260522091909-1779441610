package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAmortizationAllocationMappingTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanAmortizationAllocationMapping obj = new LoanAmortizationAllocationMapping();
        assertNotNull(obj);
    }
}