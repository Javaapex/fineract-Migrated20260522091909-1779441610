package org.apache.fineract.infrastructure.event.business.domain.loan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionMerchantIssuedRefundPreBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanTransactionMerchantIssuedRefundPreBusinessEvent obj = new LoanTransactionMerchantIssuedRefundPreBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}