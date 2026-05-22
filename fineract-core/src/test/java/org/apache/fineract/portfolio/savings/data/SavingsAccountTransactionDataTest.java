package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountTransactionData obj = new SavingsAccountTransactionData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, null, null, null, null);
        assertNotNull(obj);
        obj.isInterestPostingAndNotReversed();
        obj.isOverdraftInterestAndNotReversed();
        obj.isCredit();
        obj.isDebit();
        obj.isWithdrawalFeeAndNotReversed();
        obj.isPayCharge();
        obj.isAmountOnHold();
        obj.isAnnualFeeAndNotReversed();
        obj.isAnnualFee();
        obj.getRunningBalance();
    }
}