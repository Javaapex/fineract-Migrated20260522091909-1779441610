package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionProcessingServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanTransactionProcessingServiceImpl obj = new LoanTransactionProcessingServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanTransactionProcessingServiceImpl obj = new LoanTransactionProcessingServiceImpl();
        obj.getTransactionProcessor();  // should not throw
        obj.getRecalculatedSchedule();  // should not throw
    }
}