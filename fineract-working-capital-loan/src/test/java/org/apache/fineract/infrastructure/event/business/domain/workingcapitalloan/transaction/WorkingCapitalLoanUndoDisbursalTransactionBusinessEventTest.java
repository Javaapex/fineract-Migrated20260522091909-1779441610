package org.apache.fineract.infrastructure.event.business.domain.workingcapitalloan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanUndoDisbursalTransactionBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanUndoDisbursalTransactionBusinessEvent obj = new WorkingCapitalLoanUndoDisbursalTransactionBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}