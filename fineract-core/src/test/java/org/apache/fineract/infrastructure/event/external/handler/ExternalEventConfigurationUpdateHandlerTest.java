package org.apache.fineract.infrastructure.event.external.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventConfigurationUpdateHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalEventConfigurationUpdateHandler obj = new ExternalEventConfigurationUpdateHandler();
        assertNotNull(obj);
    }
}