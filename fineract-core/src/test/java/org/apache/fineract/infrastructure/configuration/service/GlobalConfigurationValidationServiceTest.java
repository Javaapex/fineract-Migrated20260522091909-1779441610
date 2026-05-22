package org.apache.fineract.infrastructure.configuration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalConfigurationValidationServiceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GlobalConfigurationValidationService obj = new GlobalConfigurationValidationService();
        assertNotNull(obj);
    }
}