package org.apache.fineract.infrastructure.event.business.domain.loan.reamortization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanUndoReAmortizeBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanUndoReAmortizeBusinessEvent obj = new LoanUndoReAmortizeBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}