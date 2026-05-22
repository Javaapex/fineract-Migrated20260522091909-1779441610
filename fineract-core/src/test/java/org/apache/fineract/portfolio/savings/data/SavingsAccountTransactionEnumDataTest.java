package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionEnumDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountTransactionEnumData obj = new SavingsAccountTransactionEnumData(null, null, null);
        assertNotNull(obj);
        obj.isIncomeFromInterest();
        obj.isOverDraftInterestPosting();
        obj.isDepositOrWithdrawal();
        obj.isChargeTransaction();
        obj.isAnnualFee();
        obj.isPayCharge();
        obj.isWithdrawalFee();
        obj.isCredit();
        obj.isDebit();
        obj.getEntryType();
    }
}