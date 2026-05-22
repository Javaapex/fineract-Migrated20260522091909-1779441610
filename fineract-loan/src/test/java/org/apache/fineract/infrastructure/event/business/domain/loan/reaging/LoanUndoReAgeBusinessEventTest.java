package org.apache.fineract.infrastructure.event.business.domain.loan.reaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanUndoReAgeBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanUndoReAgeBusinessEvent obj = new LoanUndoReAgeBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}