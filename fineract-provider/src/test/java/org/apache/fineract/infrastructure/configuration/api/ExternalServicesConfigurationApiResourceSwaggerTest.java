package org.apache.fineract.infrastructure.configuration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServicesConfigurationApiResourceSwaggerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalServicesConfigurationApiResourceSwagger obj = new ExternalServicesConfigurationApiResourceSwagger();
        assertNotNull(obj);
    }
}