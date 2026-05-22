package org.apache.fineract.portfolio.address.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FieldConfigurationReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FieldConfigurationReadPlatformServiceImpl obj = new FieldConfigurationReadPlatformServiceImpl(null, null);
        assertNotNull(obj);
    }
}