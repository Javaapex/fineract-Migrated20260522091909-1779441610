package org.apache.fineract.organisation.teller.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TellerApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TellerApiResource obj = new TellerApiResource();
        assertNotNull(obj);
        obj.settleCashFromCashier("test");
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TellerApiResource obj = new TellerApiResource();
        obj.getTellerData();  // should not throw
        obj.getCashierData();  // should not throw
        obj.getCashierTemplate();  // should not throw
        obj.getTransactionsForCashier();  // should not throw
        obj.getTransactionsWithSummaryForCashier();  // should not throw
        obj.getCashierTxnTemplate();  // should not throw
        obj.getTransactionData();  // should not throw
        obj.getJournalData();  // should not throw
    }
}