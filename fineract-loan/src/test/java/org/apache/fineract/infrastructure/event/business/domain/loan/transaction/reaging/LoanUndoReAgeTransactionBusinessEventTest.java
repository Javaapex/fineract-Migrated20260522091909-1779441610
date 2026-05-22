package org.apache.fineract.infrastructure.event.business.domain.loan.transaction.reaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanUndoReAgeTransactionBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanUndoReAgeTransactionBusinessEvent obj = new LoanUndoReAgeTransactionBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}