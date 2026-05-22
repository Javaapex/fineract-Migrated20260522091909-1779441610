package org.apache.fineract.infrastructure.event.external.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventConfigurationResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalEventConfigurationResponse obj = new ExternalEventConfigurationResponse();
        assertNotNull(obj);
    }
}