package org.apache.fineract.infrastructure.configuration.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateGlobalConfigurationCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateGlobalConfigurationCommand obj = new UpdateGlobalConfigurationCommand(null, null);
        assertNotNull(obj);
        obj.getGlobalConfiguration();
    }
}