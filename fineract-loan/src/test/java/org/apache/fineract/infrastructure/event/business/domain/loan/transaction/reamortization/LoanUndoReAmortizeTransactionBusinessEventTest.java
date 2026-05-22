package org.apache.fineract.infrastructure.event.business.domain.loan.transaction.reamortization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanUndoReAmortizeTransactionBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanUndoReAmortizeTransactionBusinessEvent obj = new LoanUndoReAmortizeTransactionBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}