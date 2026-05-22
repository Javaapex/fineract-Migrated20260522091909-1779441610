package org.apache.fineract.accounting.journalentry.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryTypeTest {

    @Test
    @DisplayName("Test JournalEntryType enum values")
    void testValues() throws Exception {
        JournalEntryType[] vals = JournalEntryType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (JournalEntryType v : vals) {
            assertEquals(v, JournalEntryType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (JournalEntryType v : JournalEntryType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (JournalEntryType v : JournalEntryType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (JournalEntryType v : JournalEntryType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (JournalEntryType v : JournalEntryType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test isDebitType")
    void test_isDebitType() throws Exception {
        for (JournalEntryType v : JournalEntryType.values()) {
            assertNotNull(v.isDebitType());
        }
    }
}