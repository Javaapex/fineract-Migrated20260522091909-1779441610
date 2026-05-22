package org.apache.fineract.infrastructure.event.business.domain.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAdjustTransactionBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanAdjustTransactionBusinessEvent obj = new LoanAdjustTransactionBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
        obj.getCategory();
        obj.getAggregateRootId();
    }
}