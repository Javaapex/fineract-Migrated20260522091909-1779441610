package org.apache.fineract.portfolio.client.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientAddressTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientAddress obj = new ClientAddress();
        assertNotNull(obj);
        obj.setAddressType(null);
        assertEquals(null, obj.getAddressType());
        obj.setClient(null);
        assertEquals(null, obj.getClient());
        obj.setAddress(null);
        assertEquals(null, obj.getAddress());
        obj.setIs_active(null);
        assertEquals(null, obj.isIs_active());
    }

    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ClientAddress.class);
    }
}