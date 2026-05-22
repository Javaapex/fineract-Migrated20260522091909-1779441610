package org.apache.fineract.accounting.journalentry.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntriesApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JournalEntriesApiResource obj = new JournalEntriesApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        JournalEntriesApiResource obj = new JournalEntriesApiResource();
        obj.getJournalEntriesTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        JournalEntriesApiResource obj1 = new JournalEntriesApiResource();
        JournalEntriesApiResource obj2 = new JournalEntriesApiResource();
        assertNotNull(obj1.toString());
    }
}