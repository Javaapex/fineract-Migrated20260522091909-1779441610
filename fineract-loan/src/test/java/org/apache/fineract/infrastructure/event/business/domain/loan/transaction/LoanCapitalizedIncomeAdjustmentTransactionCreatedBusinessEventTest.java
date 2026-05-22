package org.apache.fineract.infrastructure.event.business.domain.loan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCapitalizedIncomeAdjustmentTransactionCreatedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanCapitalizedIncomeAdjustmentTransactionCreatedBusinessEvent obj = new LoanCapitalizedIncomeAdjustmentTransactionCreatedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}