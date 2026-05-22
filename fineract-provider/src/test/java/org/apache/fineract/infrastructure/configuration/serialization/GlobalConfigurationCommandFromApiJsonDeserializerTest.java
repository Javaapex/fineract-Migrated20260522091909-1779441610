package org.apache.fineract.infrastructure.configuration.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalConfigurationCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GlobalConfigurationCommandFromApiJsonDeserializer obj = new GlobalConfigurationCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}