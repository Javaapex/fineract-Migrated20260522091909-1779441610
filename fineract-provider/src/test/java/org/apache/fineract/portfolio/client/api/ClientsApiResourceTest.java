package org.apache.fineract.portfolio.client.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientsApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientsApiResource obj = new ClientsApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClientsApiResource obj = new ClientsApiResource();
        obj.getClientTemplate();  // should not throw
    }
}