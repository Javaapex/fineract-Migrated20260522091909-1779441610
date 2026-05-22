package org.apache.fineract.infrastructure.event.business.domain.workingcapitalloan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCreditBalanceRefundTransactionBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanCreditBalanceRefundTransactionBusinessEvent obj = new WorkingCapitalLoanCreditBalanceRefundTransactionBusinessEvent(null, null);
        assertNotNull(obj);
        obj.getType();
    }
}