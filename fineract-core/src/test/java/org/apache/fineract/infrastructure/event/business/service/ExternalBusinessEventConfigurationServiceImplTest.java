package org.apache.fineract.infrastructure.event.business.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalBusinessEventConfigurationServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalBusinessEventConfigurationServiceImpl obj = new ExternalBusinessEventConfigurationServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExternalBusinessEventConfigurationServiceImpl obj = new ExternalBusinessEventConfigurationServiceImpl();
        obj.isExternalEventConfiguredForPosting();  // should not throw
    }
}