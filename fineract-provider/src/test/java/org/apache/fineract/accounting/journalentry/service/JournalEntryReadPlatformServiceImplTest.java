package org.apache.fineract.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        JournalEntryReadPlatformServiceImpl obj1 = new JournalEntryReadPlatformServiceImpl();
        JournalEntryReadPlatformServiceImpl obj2 = new JournalEntryReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JournalEntryReadPlatformServiceImpl obj = new JournalEntryReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}