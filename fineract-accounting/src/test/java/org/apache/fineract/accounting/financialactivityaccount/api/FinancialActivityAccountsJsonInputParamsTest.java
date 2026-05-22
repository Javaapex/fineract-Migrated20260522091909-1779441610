package org.apache.fineract.accounting.financialactivityaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccountsJsonInputParamsTest {

    @Test
    @DisplayName("Test FinancialActivityAccountsJsonInputParams enum values")
    void testValues() throws Exception {
        FinancialActivityAccountsJsonInputParams[] vals = FinancialActivityAccountsJsonInputParams.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (FinancialActivityAccountsJsonInputParams v : vals) {
            assertEquals(v, FinancialActivityAccountsJsonInputParams.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getAllValues")
    void test_getAllValues() throws Exception {
        for (FinancialActivityAccountsJsonInputParams v : FinancialActivityAccountsJsonInputParams.values()) {
            assertNotNull(v.getAllValues());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (FinancialActivityAccountsJsonInputParams v : FinancialActivityAccountsJsonInputParams.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (FinancialActivityAccountsJsonInputParams v : FinancialActivityAccountsJsonInputParams.values()) {
            assertNotNull(v.getValue());
        }
    }
}