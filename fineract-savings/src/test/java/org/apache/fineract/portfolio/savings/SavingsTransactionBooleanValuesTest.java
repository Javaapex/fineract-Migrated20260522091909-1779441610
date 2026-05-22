package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsTransactionBooleanValuesTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsTransactionBooleanValues obj = new SavingsTransactionBooleanValues(null, null, null, null, null, null);
        assertNotNull(obj);
        obj.isAccountTransfer();
        obj.isRegularTransaction();
        obj.isApplyWithdrawFee();
        obj.isInterestTransfer();
        obj.isExceptionForBalanceCheck();
        obj.isForceWithdrawal();
    }
}