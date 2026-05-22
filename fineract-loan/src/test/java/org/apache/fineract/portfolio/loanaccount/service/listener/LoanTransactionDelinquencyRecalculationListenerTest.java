package org.apache.fineract.portfolio.loanaccount.service.listener;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionDelinquencyRecalculationListenerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanTransactionDelinquencyRecalculationListener obj = new LoanTransactionDelinquencyRecalculationListener();
        assertNotNull(obj);
    }
}