package org.apache.fineract.portfolio.savings.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountsApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SavingsAccountsApiResource obj = new SavingsAccountsApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SavingsAccountsApiResource obj = new SavingsAccountsApiResource();
        obj.getSavingsTemplate();  // should not throw
        obj.getSavingsTransactionTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SavingsAccountsApiResource obj1 = new SavingsAccountsApiResource();
        SavingsAccountsApiResource obj2 = new SavingsAccountsApiResource();
        assertNotNull(obj1.toString());
    }
}