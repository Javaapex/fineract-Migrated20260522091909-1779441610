package org.apache.fineract.infrastructure.event.external.service.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventSourceProviderConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalEventSourceProviderConfig obj = new ExternalEventSourceProviderConfig();
        assertNotNull(obj);
    }
}