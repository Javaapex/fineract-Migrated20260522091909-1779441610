package org.apache.fineract.infrastructure.event.external.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventConfigurationReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalEventConfigurationReadPlatformServiceImpl obj = new ExternalEventConfigurationReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}