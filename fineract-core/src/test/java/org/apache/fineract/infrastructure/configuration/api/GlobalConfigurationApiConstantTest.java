package org.apache.fineract.infrastructure.configuration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalConfigurationApiConstantTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(GlobalConfigurationApiConstant.class);
        assertNotNull(GlobalConfigurationApiConstant.ENABLED);
        assertNotNull(GlobalConfigurationApiConstant.VALUE);
        assertNotNull(GlobalConfigurationApiConstant.DATE_VALUE);
        assertNotNull(GlobalConfigurationApiConstant.ID);
        assertNotNull(GlobalConfigurationApiConstant.CONFIGURATION_RESOURCE_NAME);
        assertNotNull(GlobalConfigurationApiConstant.localeParamName);
        assertNotNull(GlobalConfigurationApiConstant.dateFormatParamName);
        assertNotNull(GlobalConfigurationApiConstant.STRING_VALUE);
    }
}