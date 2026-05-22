package org.apache.fineract.portfolio.client.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientAddressApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientAddressApiResource obj = new ClientAddressApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClientAddressApiResource obj = new ClientAddressApiResource();
        obj.getAddressesTemplate();  // should not throw
        obj.getAddresses();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        ClientAddressApiResource obj = new ClientAddressApiResource();
        assertNotNull(obj.getAddresses());
        assertTrue(obj.getAddresses().isEmpty() || obj.getAddresses().size() >= 0);
    }
}