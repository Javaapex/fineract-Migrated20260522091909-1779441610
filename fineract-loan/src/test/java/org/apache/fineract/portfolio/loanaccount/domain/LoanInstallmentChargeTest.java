package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanInstallmentChargeTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanInstallmentCharge obj = new LoanInstallmentCharge();
        assertNotNull(obj);
        obj.setOutstandingAmount(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanInstallmentCharge obj = new LoanInstallmentCharge();
        obj.getAmountWaived();  // should not throw
        obj.getAmountOutstanding();  // should not throw
        obj.getAmount();  // should not throw
        obj.getAmountPaid();  // should not throw
        obj.isPending();  // should not throw
        obj.isChargeAmountpaid();  // should not throw
        obj.getRepaymentInstallment();  // should not throw
        obj.getAmountWrittenOff();  // should not throw
        obj.getAmountThroughChargePayment();  // should not throw
        obj.getUnpaidAmountThroughChargePayment();  // should not throw
        obj.getLoanCharge();  // should not throw
    }
}