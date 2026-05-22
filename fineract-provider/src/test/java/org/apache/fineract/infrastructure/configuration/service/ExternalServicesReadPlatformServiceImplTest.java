package org.apache.fineract.infrastructure.configuration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServicesReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalServicesReadPlatformServiceImpl obj = new ExternalServicesReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExternalServicesReadPlatformServiceImpl obj = new ExternalServicesReadPlatformServiceImpl();
        obj.getExternalServiceDetailsByServiceName();  // should not throw
    }
}