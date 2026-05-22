package org.apache.fineract.accounting.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleTypeTest {

    @Test
    @DisplayName("Test AccountingRuleType enum values")
    void testValues() throws Exception {
        AccountingRuleType[] vals = AccountingRuleType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (AccountingRuleType v : vals) {
            assertEquals(v, AccountingRuleType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (AccountingRuleType v : AccountingRuleType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (AccountingRuleType v : AccountingRuleType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test toEnumOptionData")
    void test_toEnumOptionData() throws Exception {
        for (AccountingRuleType v : AccountingRuleType.values()) {
            assertNotNull(v.toEnumOptionData());
        }
    }

    @Test
    @DisplayName("Test toStringEnumOptionData")
    void test_toStringEnumOptionData() throws Exception {
        for (AccountingRuleType v : AccountingRuleType.values()) {
            assertNotNull(v.toStringEnumOptionData());
        }
    }
}