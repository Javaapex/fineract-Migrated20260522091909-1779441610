package org.apache.fineract.accounting.journalentry.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryJsonInputParamsTest {

    @Test
    @DisplayName("Test JournalEntryJsonInputParams enum values")
    void testValues() throws Exception {
        JournalEntryJsonInputParams[] vals = JournalEntryJsonInputParams.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (JournalEntryJsonInputParams v : vals) {
            assertEquals(v, JournalEntryJsonInputParams.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getAllValues")
    void test_getAllValues() throws Exception {
        for (JournalEntryJsonInputParams v : JournalEntryJsonInputParams.values()) {
            assertNotNull(v.getAllValues());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (JournalEntryJsonInputParams v : JournalEntryJsonInputParams.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (JournalEntryJsonInputParams v : JournalEntryJsonInputParams.values()) {
            assertNotNull(v.getValue());
        }
    }
}