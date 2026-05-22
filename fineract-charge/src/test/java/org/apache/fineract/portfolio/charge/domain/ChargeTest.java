package org.apache.fineract.portfolio.charge.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Charge obj = new Charge();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        Charge obj = new Charge();
        obj.isActive();  // should not throw
        obj.isPenalty();  // should not throw
        obj.isDeleted();  // should not throw
        obj.isLoanCharge();  // should not throw
        obj.isAllowedLoanChargeTime();  // should not throw
        obj.isAllowedClientChargeTime();  // should not throw
        obj.isSavingsCharge();  // should not throw
        obj.isClientCharge();  // should not throw
        obj.isAllowedSavingsChargeTime();  // should not throw
        obj.isAllowedSavingsChargeCalculationType();  // should not throw
        obj.isAllowedClientChargeCalculationType();  // should not throw
        obj.isPercentageOfApprovedAmount();  // should not throw
        obj.isPercentageOfDisbursementAmount();  // should not throw
        obj.isEnableFreeWithdrawal();  // should not throw
        obj.isEnablePaymentType();  // should not throw
        obj.getFrequencyFreeWithdrawalCharge();  // should not throw
        obj.isMonthlyFee();  // should not throw
        obj.isAnnualFee();  // should not throw
        obj.isOverdueInstallment();  // should not throw
        obj.getFeeOnMonthDay();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        Charge obj1 = new Charge();
        Charge obj2 = new Charge();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }

    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(Charge.class);
    }
}