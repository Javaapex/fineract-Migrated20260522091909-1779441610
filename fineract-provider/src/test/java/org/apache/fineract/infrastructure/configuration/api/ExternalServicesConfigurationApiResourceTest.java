package org.apache.fineract.infrastructure.configuration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServicesConfigurationApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalServicesConfigurationApiResource obj = new ExternalServicesConfigurationApiResource();
        assertNotNull(obj);
    }
}