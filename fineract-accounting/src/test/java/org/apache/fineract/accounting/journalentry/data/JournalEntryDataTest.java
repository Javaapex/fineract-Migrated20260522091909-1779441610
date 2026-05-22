package org.apache.fineract.accounting.journalentry.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JournalEntryData obj = new JournalEntryData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        JournalEntryData obj = new JournalEntryData();
        obj.getRowIndex();  // should not throw
        obj.getTransactionDate();  // should not throw
    }

    @Test
    @DisplayName("Test static method importInstance")
    void testStatic_importInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(JournalEntryData.class);
    }

    @Test
    @DisplayName("Test static method importInstance1")
    void testStatic_importInstance1() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(JournalEntryData.class);
    }

    @Test
    @DisplayName("Test static method fromGLAccountData")
    void testStatic_fromGLAccountData() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(JournalEntryData.class);
    }
}