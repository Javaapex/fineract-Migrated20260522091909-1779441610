package org.apache.fineract.accounting.journalentry.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingJournalEntryConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingJournalEntryConfiguration obj = new AccountingJournalEntryConfiguration();
        assertNotNull(obj);
    }
}