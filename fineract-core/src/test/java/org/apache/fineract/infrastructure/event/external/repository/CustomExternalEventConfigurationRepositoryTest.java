package org.apache.fineract.infrastructure.event.external.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CustomExternalEventConfigurationRepositoryTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(CustomExternalEventConfigurationRepository.class);
    }
}