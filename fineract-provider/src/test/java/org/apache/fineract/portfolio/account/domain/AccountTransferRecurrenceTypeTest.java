package org.apache.fineract.portfolio.account.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransferRecurrenceTypeTest {

    @Test
    @DisplayName("Test AccountTransferRecurrenceType enum values")
    void testValues() throws Exception {
        AccountTransferRecurrenceType[] vals = AccountTransferRecurrenceType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (AccountTransferRecurrenceType v : vals) {
            assertEquals(v, AccountTransferRecurrenceType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (AccountTransferRecurrenceType v : AccountTransferRecurrenceType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (AccountTransferRecurrenceType v : AccountTransferRecurrenceType.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (AccountTransferRecurrenceType v : AccountTransferRecurrenceType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (AccountTransferRecurrenceType v : AccountTransferRecurrenceType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isPeriodicRecurrence")
    void test_isPeriodicRecurrence() throws Exception {
        for (AccountTransferRecurrenceType v : AccountTransferRecurrenceType.values()) {
            assertNotNull(v.isPeriodicRecurrence());
        }
    }
}