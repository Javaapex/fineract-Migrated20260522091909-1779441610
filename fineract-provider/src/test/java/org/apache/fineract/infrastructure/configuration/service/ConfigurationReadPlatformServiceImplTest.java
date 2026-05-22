package org.apache.fineract.infrastructure.configuration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ConfigurationReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ConfigurationReadPlatformServiceImpl obj = new ConfigurationReadPlatformServiceImpl(null, null, null);
        assertNotNull(obj);
    }
}