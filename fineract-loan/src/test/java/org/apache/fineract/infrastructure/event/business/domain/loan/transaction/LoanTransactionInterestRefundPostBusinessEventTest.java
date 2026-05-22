package org.apache.fineract.infrastructure.event.business.domain.loan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionInterestRefundPostBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanTransactionInterestRefundPostBusinessEvent obj = new LoanTransactionInterestRefundPostBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}