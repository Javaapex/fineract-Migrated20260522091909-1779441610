package org.apache.fineract.portfolio.loanaccount.domain.transactionprocessor.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestPrincipalPenaltyFeesOrderLoanRepaymentScheduleTransactionProcessorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InterestPrincipalPenaltyFeesOrderLoanRepaymentScheduleTransactionProcessor obj = new InterestPrincipalPenaltyFeesOrderLoanRepaymentScheduleTransactionProcessor(null, null, null);
        assertNotNull(obj);
        obj.getCode();
        obj.getName();
        obj.isInterestFirstRepaymentScheduleTransactionProcessor();
    }
}