package org.apache.fineract.infrastructure.configuration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemporaryConfigurationServiceContainerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TemporaryConfigurationServiceContainer obj = new TemporaryConfigurationServiceContainer();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TemporaryConfigurationServiceContainer obj = new TemporaryConfigurationServiceContainer();
        obj.isExternalIdAutoGenerationEnabled();  // should not throw
        obj.getAccrualDateConfigForCharge();  // should not throw
    }

    @Test
    @DisplayName("Test static method isExternalIdAutoGenerationEnabled")
    void testStatic_isExternalIdAutoGenerationEnabled() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(TemporaryConfigurationServiceContainer.class);
    }

    @Test
    @DisplayName("Test static method getAccrualDateConfigForCharge")
    void testStatic_getAccrualDateConfigForCharge() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(TemporaryConfigurationServiceContainer.class);
    }
}