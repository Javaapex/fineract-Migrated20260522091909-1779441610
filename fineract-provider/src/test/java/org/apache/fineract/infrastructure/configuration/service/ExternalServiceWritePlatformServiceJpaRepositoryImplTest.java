package org.apache.fineract.infrastructure.configuration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServiceWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalServiceWritePlatformServiceJpaRepositoryImpl obj = new ExternalServiceWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}