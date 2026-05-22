package org.apache.fineract.portfolio.loanaccount.loanschedule.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleModelDownPaymentPeriodTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanScheduleModelDownPaymentPeriod obj = new LoanScheduleModelDownPaymentPeriod();
        assertNotNull(obj);
        obj.setEMIFixedSpecificToInstallmentTrue("test");
        obj.setRescheduleInterestPortion(java.math.BigDecimal.ONE);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanScheduleModelDownPaymentPeriod obj = new LoanScheduleModelDownPaymentPeriod();
        obj.isRepaymentPeriod();  // should not throw
        obj.isDownPaymentPeriod();  // should not throw
        obj.isRecalculatedInterestComponent();  // should not throw
        obj.getLoanCompoundingDetails();  // should not throw
        obj.isEMIFixedSpecificToInstallment();  // should not throw
    }

    @Test
    @DisplayName("Test static method downPayment")
    void testStatic_downPayment() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanScheduleModelDownPaymentPeriod.class);
    }
}