package org.apache.fineract.infrastructure.event.business.domain.loan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionRecoveryPaymentPreBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanTransactionRecoveryPaymentPreBusinessEvent obj = new LoanTransactionRecoveryPaymentPreBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}