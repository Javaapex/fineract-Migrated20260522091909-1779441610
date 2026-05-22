package org.apache.fineract.portfolio.loanaccount.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HeavensFamilyLoanRepaymentScheduleTransactionProcessorConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HeavensFamilyLoanRepaymentScheduleTransactionProcessorCondition obj = new HeavensFamilyLoanRepaymentScheduleTransactionProcessorCondition();
        assertNotNull(obj);
    }
}