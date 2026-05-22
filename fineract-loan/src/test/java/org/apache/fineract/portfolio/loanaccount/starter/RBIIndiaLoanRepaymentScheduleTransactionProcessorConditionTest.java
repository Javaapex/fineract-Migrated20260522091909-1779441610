package org.apache.fineract.portfolio.loanaccount.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RBIIndiaLoanRepaymentScheduleTransactionProcessorConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RBIIndiaLoanRepaymentScheduleTransactionProcessorCondition obj = new RBIIndiaLoanRepaymentScheduleTransactionProcessorCondition();
        assertNotNull(obj);
    }
}