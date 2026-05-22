package org.apache.fineract.infrastructure.event.business.domain.loan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeAdjustmentPreBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanChargeAdjustmentPreBusinessEvent obj = new LoanChargeAdjustmentPreBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}