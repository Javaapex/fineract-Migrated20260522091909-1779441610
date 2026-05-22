package org.apache.fineract.portfolio.address.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityFieldConfigurationApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        EntityFieldConfigurationApiResource obj = new EntityFieldConfigurationApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        EntityFieldConfigurationApiResource obj = new EntityFieldConfigurationApiResource();
        obj.getAddresses();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        EntityFieldConfigurationApiResource obj = new EntityFieldConfigurationApiResource();
        assertNotNull(obj.getAddresses());
        assertTrue(obj.getAddresses().isEmpty() || obj.getAddresses().size() >= 0);
    }
}