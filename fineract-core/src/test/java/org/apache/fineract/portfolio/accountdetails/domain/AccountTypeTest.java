package org.apache.fineract.portfolio.accountdetails.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTypeTest {

    @Test
    @DisplayName("Test AccountType enum values")
    void testValues() throws Exception {
        AccountType[] vals = AccountType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (AccountType v : vals) {
            assertEquals(v, AccountType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (AccountType v : AccountType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test fromName")
    void test_fromName() throws Exception {
        for (AccountType v : AccountType.values()) {
            assertNotNull(v.fromName());
        }
    }

    @Test
    @DisplayName("Test toEnumOptionData")
    void test_toEnumOptionData() throws Exception {
        for (AccountType v : AccountType.values()) {
            assertNotNull(v.toEnumOptionData());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (AccountType v : AccountType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (AccountType v : AccountType.values()) {
            assertNotNull(v.getCode());
        }
    }
}