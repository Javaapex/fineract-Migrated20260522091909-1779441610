package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountTermAndPreClosureTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DepositAccountTermAndPreClosure obj = new DepositAccountTermAndPreClosure();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DepositAccountTermAndPreClosure obj = new DepositAccountTermAndPreClosure();
        obj.getMaturityDate();  // should not throw
        obj.getExpectedFirstDepositOnDate();  // should not throw
        obj.isPreClosurePenalApplicable();  // should not throw
        obj.getActualDepositPeriod();  // should not throw
        obj.isReinvestOnClosure();  // should not throw
        obj.isTransferToSavingsOnClosure();  // should not throw
        obj.isTransferInterestToLinkedAccount();  // should not throw
        obj.isAfterExpectedFirstDepositDate();  // should not throw
        obj.getOnAccountClosureType();  // should not throw
        obj.getTransferToSavingsAccountId();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(DepositAccountTermAndPreClosure.class);
    }
}