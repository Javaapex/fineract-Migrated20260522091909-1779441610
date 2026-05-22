package org.apache.fineract.infrastructure.event.business.domain.loan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanBuyDownFeeAdjustmentTransactionCreatedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanBuyDownFeeAdjustmentTransactionCreatedBusinessEvent obj = new LoanBuyDownFeeAdjustmentTransactionCreatedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}