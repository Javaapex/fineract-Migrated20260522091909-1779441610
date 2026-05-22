package org.apache.fineract.infrastructure.event.business.domain.loan.charge;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanWaiveChargeUndoBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanWaiveChargeUndoBusinessEvent obj = new LoanWaiveChargeUndoBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}