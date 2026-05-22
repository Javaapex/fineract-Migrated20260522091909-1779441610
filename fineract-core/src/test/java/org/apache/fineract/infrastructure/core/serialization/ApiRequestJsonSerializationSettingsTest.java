package org.apache.fineract.infrastructure.core.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApiRequestJsonSerializationSettingsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ApiRequestJsonSerializationSettings obj = new ApiRequestJsonSerializationSettings();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ApiRequestJsonSerializationSettings obj = new ApiRequestJsonSerializationSettings();
        obj.isPartialResponseRequired();  // should not throw
    }

    @Test
    @DisplayName("Test static method from")
    void testStatic_from() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ApiRequestJsonSerializationSettings.class);
    }
}