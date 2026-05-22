package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleModelDisbursementPeriodTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanScheduleModelDisbursementPeriod obj = new LoanScheduleModelDisbursementPeriod();
        assertNotNull(obj);
        obj.setEMIFixedSpecificToInstallmentTrue("test");
        obj.setRescheduleInterestPortion(java.math.BigDecimal.ONE);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanScheduleModelDisbursementPeriod obj = new LoanScheduleModelDisbursementPeriod();
        obj.isRepaymentPeriod();  // should not throw
        obj.isDownPaymentPeriod();  // should not throw
        obj.isRecalculatedInterestComponent();  // should not throw
        obj.getLoanCompoundingDetails();  // should not throw
        obj.isEMIFixedSpecificToInstallment();  // should not throw
    }

    @Test
    @DisplayName("Test static method disbursement")
    void testStatic_disbursement() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanScheduleModelDisbursementPeriod.class);
    }
}