package org.apache.fineract.infrastructure.event.external.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventConfigurationWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalEventConfigurationWritePlatformServiceImpl obj = new ExternalEventConfigurationWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}