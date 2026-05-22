package org.apache.fineract.infrastructure.event.external.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventJMSConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalEventJMSConfiguration obj = new ExternalEventJMSConfiguration();
        assertNotNull(obj);
    }
}