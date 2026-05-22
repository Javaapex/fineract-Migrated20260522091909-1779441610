package org.apache.fineract.organisation.teller.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashierTxnTypeTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(CashierTxnType.class);
        assertNotNull(CashierTxnType.ALLOCATE);
        assertNotNull(CashierTxnType.SETTLE);
        assertNotNull(CashierTxnType.INWARD_CASH_TXN);
        assertNotNull(CashierTxnType.OUTWARD_CASH_TXN);
    }
}