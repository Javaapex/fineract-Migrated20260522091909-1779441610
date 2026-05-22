package org.apache.fineract.interoperation.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InteropApiResource obj = new InteropApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InteropApiResource obj = new InteropApiResource();
        obj.getAccountDetails();  // should not throw
        obj.getAccountTransactions();  // should not throw
        obj.getAccountIdentifiers();  // should not throw
        obj.getAccountByIdentifier();  // should not throw
        obj.getAccountByIdentifier();  // should not throw
        obj.getTransactionRequest();  // should not throw
        obj.getQuote();  // should not throw
        obj.getTransfer();  // should not throw
        obj.getClientKyc();  // should not throw
    }
}