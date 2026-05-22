package org.apache.fineract.infrastructure.event.business.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalBusinessEventConfigurationServiceTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(ExternalBusinessEventConfigurationService.class);
    }
}