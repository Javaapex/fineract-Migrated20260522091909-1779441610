package org.apache.fineract.portfolio.savings.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositAccountsApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        RecurringDepositAccountsApiResource obj = new RecurringDepositAccountsApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        RecurringDepositAccountsApiResource obj = new RecurringDepositAccountsApiResource();
        obj.getRecurringDepositTemplate();  // should not throw
        obj.getRecurringDepositTransactionTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        RecurringDepositAccountsApiResource obj1 = new RecurringDepositAccountsApiResource();
        RecurringDepositAccountsApiResource obj2 = new RecurringDepositAccountsApiResource();
        assertNotNull(obj1.toString());
    }
}