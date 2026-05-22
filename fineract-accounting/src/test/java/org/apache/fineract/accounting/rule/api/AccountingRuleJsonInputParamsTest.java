package org.apache.fineract.accounting.rule.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleJsonInputParamsTest {

    @Test
    @DisplayName("Test AccountingRuleJsonInputParams enum values")
    void testValues() throws Exception {
        AccountingRuleJsonInputParams[] vals = AccountingRuleJsonInputParams.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (AccountingRuleJsonInputParams v : vals) {
            assertEquals(v, AccountingRuleJsonInputParams.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getAllValues")
    void test_getAllValues() throws Exception {
        for (AccountingRuleJsonInputParams v : AccountingRuleJsonInputParams.values()) {
            assertNotNull(v.getAllValues());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (AccountingRuleJsonInputParams v : AccountingRuleJsonInputParams.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (AccountingRuleJsonInputParams v : AccountingRuleJsonInputParams.values()) {
            assertNotNull(v.getValue());
        }
    }
}