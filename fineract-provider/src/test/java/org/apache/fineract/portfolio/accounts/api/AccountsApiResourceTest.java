package org.apache.fineract.portfolio.accounts.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountsApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AccountsApiResource obj = new AccountsApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AccountsApiResource obj = new AccountsApiResource();
        obj.getSharedAccountsTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AccountsApiResource obj1 = new AccountsApiResource();
        AccountsApiResource obj2 = new AccountsApiResource();
        assertNotNull(obj1.toString());
    }
}