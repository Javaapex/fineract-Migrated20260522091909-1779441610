package org.apache.fineract.portfolio.loanaccount.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EarlyRepaymentLoanRepaymentScheduleTransactionProcessorConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EarlyRepaymentLoanRepaymentScheduleTransactionProcessorCondition obj = new EarlyRepaymentLoanRepaymentScheduleTransactionProcessorCondition();
        assertNotNull(obj);
    }
}