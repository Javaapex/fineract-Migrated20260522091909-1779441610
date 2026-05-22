package org.apache.fineract.portfolio.loanaccount.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestPrincipalPenaltiesFeesLoanRepaymentScheduleTransactionProcessorConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestPrincipalPenaltiesFeesLoanRepaymentScheduleTransactionProcessorCondition obj = new InterestPrincipalPenaltiesFeesLoanRepaymentScheduleTransactionProcessorCondition();
        assertNotNull(obj);
    }
}