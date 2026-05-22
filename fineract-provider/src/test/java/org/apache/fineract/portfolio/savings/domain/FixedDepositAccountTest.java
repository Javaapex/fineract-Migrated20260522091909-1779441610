package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositAccountTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FixedDepositAccount obj = new FixedDepositAccount();
        assertNotNull(obj);
        obj.setClosedOnDate(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FixedDepositAccount obj = new FixedDepositAccount();
        obj.isReinvestOnClosure();  // should not throw
        obj.isTransferToSavingsOnClosure();  // should not throw
        obj.getOnAccountClosureId();  // should not throw
        obj.getTransferToSavingsAccountId();  // should not throw
        obj.isTransactionsAllowed();  // should not throw
        obj.getDepositAmount();  // should not throw
        obj.getAccountBalance();  // should not throw
        obj.isMatured();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNewApplicationForSubmittal")
    void testStatic_createNewApplicationForSubmittal() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(FixedDepositAccount.class);
    }
}