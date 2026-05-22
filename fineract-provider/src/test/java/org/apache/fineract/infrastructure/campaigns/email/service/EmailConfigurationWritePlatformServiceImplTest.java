package org.apache.fineract.infrastructure.campaigns.email.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailConfigurationWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EmailConfigurationWritePlatformServiceImpl obj = new EmailConfigurationWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}