package org.apache.fineract.infrastructure.configuration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalConfigurationWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GlobalConfigurationWritePlatformServiceJpaRepositoryImpl obj = new GlobalConfigurationWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}