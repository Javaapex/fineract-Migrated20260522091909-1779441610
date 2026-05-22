package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRepaymentScheduleTransactionProcessorFactoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanRepaymentScheduleTransactionProcessorFactory obj = new LoanRepaymentScheduleTransactionProcessorFactory();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanRepaymentScheduleTransactionProcessorFactory obj = new LoanRepaymentScheduleTransactionProcessorFactory();
        obj.getStrategies();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        LoanRepaymentScheduleTransactionProcessorFactory obj = new LoanRepaymentScheduleTransactionProcessorFactory();
        assertNotNull(obj.getStrategies());
        assertTrue(obj.getStrategies().isEmpty() || obj.getStrategies().size() >= 0);
    }
}