package org.apache.fineract.infrastructure.event.external.repository.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventConfigurationTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalEventConfiguration obj = new ExternalEventConfiguration();
        assertNotNull(obj);
        obj.setEnabled(true);
    }
}