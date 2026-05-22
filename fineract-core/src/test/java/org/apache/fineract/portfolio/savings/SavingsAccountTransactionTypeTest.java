package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionTypeTest {

    @Test
    @DisplayName("Test SavingsAccountTransactionType enum values")
    void testValues() throws Exception {
        SavingsAccountTransactionType[] vals = SavingsAccountTransactionType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsAccountTransactionType v : vals) {
            assertEquals(v, SavingsAccountTransactionType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getId")
    void test_getId() throws Exception {
        for (SavingsAccountTransactionType v : SavingsAccountTransactionType.values()) {
            assertNotNull(v.getId());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (SavingsAccountTransactionType v : SavingsAccountTransactionType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test isCreditEntryType")
    void test_isCreditEntryType() throws Exception {
        for (SavingsAccountTransactionType v : SavingsAccountTransactionType.values()) {
            assertNotNull(v.isCreditEntryType());
        }
    }

    @Test
    @DisplayName("Test isDebitEntryType")
    void test_isDebitEntryType() throws Exception {
        for (SavingsAccountTransactionType v : SavingsAccountTransactionType.values()) {
            assertNotNull(v.isDebitEntryType());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SavingsAccountTransactionType v : SavingsAccountTransactionType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}