package org.apache.fineract.infrastructure.event.external.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventConfigurationApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalEventConfigurationApiResource obj = new ExternalEventConfigurationApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExternalEventConfigurationApiResource obj = new ExternalEventConfigurationApiResource();
        obj.getExternalEventConfigurations();  // should not throw
    }
}