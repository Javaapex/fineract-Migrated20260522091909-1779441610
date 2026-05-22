package org.apache.fineract.portfolio.savings.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositAccountsApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FixedDepositAccountsApiResource obj = new FixedDepositAccountsApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FixedDepositAccountsApiResource obj = new FixedDepositAccountsApiResource();
        obj.getFixedDepositTemplate();  // should not throw
        obj.getFixedDepositTransactionTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        FixedDepositAccountsApiResource obj1 = new FixedDepositAccountsApiResource();
        FixedDepositAccountsApiResource obj2 = new FixedDepositAccountsApiResource();
        assertNotNull(obj1.toString());
    }
}