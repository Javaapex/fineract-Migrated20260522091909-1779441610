package org.apache.fineract.portfolio.loanaccount.service.reamortization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAmortizationServiceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanReAmortizationService obj = new LoanReAmortizationService();
        assertNotNull(obj);
    }
}