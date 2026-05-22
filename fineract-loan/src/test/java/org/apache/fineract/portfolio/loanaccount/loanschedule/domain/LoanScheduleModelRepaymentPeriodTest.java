package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleModelRepaymentPeriodTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanScheduleModelRepaymentPeriod obj = new LoanScheduleModelRepaymentPeriod(null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.isRepaymentPeriod();
        obj.isDownPaymentPeriod();
        obj.isRecalculatedInterestComponent();
        obj.getLoanCompoundingDetails();
        obj.isEMIFixedSpecificToInstallment();
    }
}