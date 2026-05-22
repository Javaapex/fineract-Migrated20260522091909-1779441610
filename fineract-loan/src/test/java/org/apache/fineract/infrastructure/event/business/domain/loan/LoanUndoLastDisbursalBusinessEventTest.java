package org.apache.fineract.infrastructure.event.business.domain.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanUndoLastDisbursalBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanUndoLastDisbursalBusinessEvent obj = new LoanUndoLastDisbursalBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}