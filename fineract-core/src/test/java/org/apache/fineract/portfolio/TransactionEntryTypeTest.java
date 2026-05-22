package org.apache.fineract.portfolio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransactionEntryTypeTest {

    @Test
    @DisplayName("Test TransactionEntryType enum values")
    void testValues() throws Exception {
        TransactionEntryType[] vals = TransactionEntryType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (TransactionEntryType v : vals) {
            assertEquals(v, TransactionEntryType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test isCredit")
    void test_isCredit() throws Exception {
        for (TransactionEntryType v : TransactionEntryType.values()) {
            assertNotNull(v.isCredit());
        }
    }

    @Test
    @DisplayName("Test isDebit")
    void test_isDebit() throws Exception {
        for (TransactionEntryType v : TransactionEntryType.values()) {
            assertNotNull(v.isDebit());
        }
    }

    @Test
    @DisplayName("Test getReversal")
    void test_getReversal() throws Exception {
        for (TransactionEntryType v : TransactionEntryType.values()) {
            assertNotNull(v.getReversal());
        }
    }

    @Test
    @DisplayName("Test toEnumOptionData")
    void test_toEnumOptionData() throws Exception {
        for (TransactionEntryType v : TransactionEntryType.values()) {
            assertNotNull(v.toEnumOptionData());
        }
    }

    @Test
    @DisplayName("Test toStringEnumOptionData")
    void test_toStringEnumOptionData() throws Exception {
        for (TransactionEntryType v : TransactionEntryType.values()) {
            assertNotNull(v.toStringEnumOptionData());
        }
    }
}