package org.apache.fineract.infrastructure.configuration.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateGlobalConfigurationCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateGlobalConfigurationCommandHandler obj = new UpdateGlobalConfigurationCommandHandler(null);
        assertNotNull(obj);
    }
}