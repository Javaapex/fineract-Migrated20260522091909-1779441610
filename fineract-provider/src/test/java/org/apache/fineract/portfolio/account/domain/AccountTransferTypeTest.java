package org.apache.fineract.portfolio.account.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransferTypeTest {

    @Test
    @DisplayName("Test AccountTransferType enum values")
    void testValues() throws Exception {
        AccountTransferType[] vals = AccountTransferType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (AccountTransferType v : vals) {
            assertEquals(v, AccountTransferType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (AccountTransferType v : AccountTransferType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (AccountTransferType v : AccountTransferType.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (AccountTransferType v : AccountTransferType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (AccountTransferType v : AccountTransferType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isAccountTransfer")
    void test_isAccountTransfer() throws Exception {
        for (AccountTransferType v : AccountTransferType.values()) {
            assertNotNull(v.isAccountTransfer());
        }
    }
}