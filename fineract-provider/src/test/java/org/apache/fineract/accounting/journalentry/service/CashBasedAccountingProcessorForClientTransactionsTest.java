package org.apache.fineract.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashBasedAccountingProcessorForClientTransactionsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CashBasedAccountingProcessorForClientTransactions obj = new CashBasedAccountingProcessorForClientTransactions();
        assertNotNull(obj);
    }
}