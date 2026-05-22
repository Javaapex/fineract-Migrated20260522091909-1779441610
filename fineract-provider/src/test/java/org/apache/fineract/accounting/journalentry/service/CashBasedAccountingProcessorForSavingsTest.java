package org.apache.fineract.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashBasedAccountingProcessorForSavingsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CashBasedAccountingProcessorForSavings obj = new CashBasedAccountingProcessorForSavings();
        assertNotNull(obj);
    }
}