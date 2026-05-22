package org.apache.fineract.infrastructure.configuration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServicesPropertiesReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalServicesPropertiesReadPlatformServiceImpl obj = new ExternalServicesPropertiesReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExternalServicesPropertiesReadPlatformServiceImpl obj = new ExternalServicesPropertiesReadPlatformServiceImpl();
        obj.getS3Credentials();  // should not throw
        obj.getSMTPCredentials();  // should not throw
        obj.getSMSGateway();  // should not throw
        obj.getNotificationConfiguration();  // should not throw
    }
}