package org.apache.fineract.infrastructure.event.business.domain.workingcapitalloan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanRepaymentTransactionBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanRepaymentTransactionBusinessEvent obj = new WorkingCapitalLoanRepaymentTransactionBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}