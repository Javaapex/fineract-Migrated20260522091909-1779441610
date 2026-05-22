package org.apache.fineract.infrastructure.campaigns.email.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailConfigurationReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EmailConfigurationReadPlatformServiceImpl obj = new EmailConfigurationReadPlatformServiceImpl(null);
        assertNotNull(obj);
    }
}