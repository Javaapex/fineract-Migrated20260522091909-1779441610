package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RepaymentScheduleRelatedLoanDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RepaymentScheduleRelatedLoanData obj = new RepaymentScheduleRelatedLoanData(null, null, null, null, null, null);
        assertNotNull(obj);
        obj.isDisbursed();
        obj.getCurrency();
        obj.getInArrearsTolerance();
        obj.getTotalFeeChargesAtDisbursement();
    }
}