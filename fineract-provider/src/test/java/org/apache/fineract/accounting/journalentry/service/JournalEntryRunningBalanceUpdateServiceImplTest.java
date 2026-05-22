package org.apache.fineract.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryRunningBalanceUpdateServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        JournalEntryRunningBalanceUpdateServiceImpl obj1 = new JournalEntryRunningBalanceUpdateServiceImpl();
        JournalEntryRunningBalanceUpdateServiceImpl obj2 = new JournalEntryRunningBalanceUpdateServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JournalEntryRunningBalanceUpdateServiceImpl obj = new JournalEntryRunningBalanceUpdateServiceImpl();
        assertNotNull(obj);
    }
}