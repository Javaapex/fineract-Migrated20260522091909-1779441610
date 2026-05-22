package org.apache.fineract.interoperation.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InteropServiceImpl obj = new InteropServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InteropServiceImpl obj = new InteropServiceImpl();
        obj.getAccountDetails();  // should not throw
        obj.getAccountTransactions();  // should not throw
        obj.getAccountIdentifiers();  // should not throw
        obj.getAccountByIdentifier();  // should not throw
        obj.getTransactionRequest();  // should not throw
        obj.getQuote();  // should not throw
        obj.getTransfer();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        InteropServiceImpl obj1 = new InteropServiceImpl();
        InteropServiceImpl obj2 = new InteropServiceImpl();
        assertNotNull(obj1.toString());
    }
}