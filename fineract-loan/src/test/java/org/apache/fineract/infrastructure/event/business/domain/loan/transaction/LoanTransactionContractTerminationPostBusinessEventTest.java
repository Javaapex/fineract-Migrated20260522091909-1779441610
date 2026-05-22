package org.apache.fineract.infrastructure.event.business.domain.loan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionContractTerminationPostBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanTransactionContractTerminationPostBusinessEvent obj = new LoanTransactionContractTerminationPostBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}