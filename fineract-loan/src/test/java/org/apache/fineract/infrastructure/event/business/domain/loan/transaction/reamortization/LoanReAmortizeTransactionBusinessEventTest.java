package org.apache.fineract.infrastructure.event.business.domain.loan.transaction.reamortization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAmortizeTransactionBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanReAmortizeTransactionBusinessEvent obj = new LoanReAmortizeTransactionBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}