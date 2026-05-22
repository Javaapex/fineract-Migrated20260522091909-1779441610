package org.apache.fineract.portfolio.account.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountAssociationTypeTest {

    @Test
    @DisplayName("Test AccountAssociationType enum values")
    void testValues() throws Exception {
        AccountAssociationType[] vals = AccountAssociationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (AccountAssociationType v : vals) {
            assertEquals(v, AccountAssociationType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (AccountAssociationType v : AccountAssociationType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (AccountAssociationType v : AccountAssociationType.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (AccountAssociationType v : AccountAssociationType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (AccountAssociationType v : AccountAssociationType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isLinkedAccountAssociation")
    void test_isLinkedAccountAssociation() throws Exception {
        for (AccountAssociationType v : AccountAssociationType.values()) {
            assertNotNull(v.isLinkedAccountAssociation());
        }
    }
}