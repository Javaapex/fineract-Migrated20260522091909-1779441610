package org.apache.fineract.infrastructure.event.business.domain.workingcapitalloan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDiscountFeeTransactionBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanDiscountFeeTransactionBusinessEvent obj = new WorkingCapitalLoanDiscountFeeTransactionBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}