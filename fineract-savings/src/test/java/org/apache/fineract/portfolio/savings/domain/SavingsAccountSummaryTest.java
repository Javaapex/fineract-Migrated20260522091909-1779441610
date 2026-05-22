package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountSummaryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SavingsAccountSummary obj = new SavingsAccountSummary();
        assertNotNull(obj);
        obj.setAccountBalance(java.math.BigDecimal.ONE);
        assertEquals(java.math.BigDecimal.ONE, obj.getAccountBalance());
        obj.setInterestPostedTillDate(null);
        assertEquals(null, obj.getInterestPostedTillDate());
        obj.setRunningBalanceOnPivotDate(null);
        assertEquals(null, obj.getRunningBalanceOnPivotDate());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SavingsAccountSummary obj = new SavingsAccountSummary();
        obj.isLessThanOrEqualToAccountBalance();  // should not throw
        obj.getTotalInterestPosted();  // should not throw
        obj.getLastInterestCalculationDate();  // should not throw
        obj.getTotalWithdrawals();  // should not throw
        obj.getTotalDeposits();  // should not throw
        obj.getTotalWithdrawalFees();  // should not throw
        obj.getTotalFeeCharge();  // should not throw
        obj.getTotalPenaltyCharge();  // should not throw
        obj.getTotalAnnualFees();  // should not throw
        obj.getTotalInterestEarned();  // should not throw
        obj.getTotalOverdraftInterestDerived();  // should not throw
        obj.getTotalWithholdTax();  // should not throw
    }
}