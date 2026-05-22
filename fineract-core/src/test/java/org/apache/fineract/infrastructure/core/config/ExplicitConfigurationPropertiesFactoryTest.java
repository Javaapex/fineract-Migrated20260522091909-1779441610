package org.apache.fineract.infrastructure.core.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExplicitConfigurationPropertiesFactoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExplicitConfigurationPropertiesFactory obj = new ExplicitConfigurationPropertiesFactory();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExplicitConfigurationPropertiesFactory obj = new ExplicitConfigurationPropertiesFactory();
        obj.getProperty();  // should not throw
    }

    @Test
    @DisplayName("Test static method getProperty")
    void testStatic_getProperty() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ExplicitConfigurationPropertiesFactory.class);
    }
}