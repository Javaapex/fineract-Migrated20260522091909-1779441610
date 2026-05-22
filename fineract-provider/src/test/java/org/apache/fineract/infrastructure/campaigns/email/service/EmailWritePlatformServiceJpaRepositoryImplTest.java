package org.apache.fineract.infrastructure.campaigns.email.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EmailWritePlatformServiceJpaRepositoryImpl obj = new EmailWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}