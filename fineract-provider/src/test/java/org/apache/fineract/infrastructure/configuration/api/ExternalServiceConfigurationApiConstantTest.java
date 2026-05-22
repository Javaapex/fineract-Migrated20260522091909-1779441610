package org.apache.fineract.infrastructure.configuration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServiceConfigurationApiConstantTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ExternalServiceConfigurationApiConstant.class);
        assertNotNull(ExternalServiceConfigurationApiConstant.NAME);
        assertNotNull(ExternalServiceConfigurationApiConstant.VALUE);
        assertNotNull(ExternalServiceConfigurationApiConstant.EXTERNAL_SERVICE_RESOURCE_NAME);
    }
}