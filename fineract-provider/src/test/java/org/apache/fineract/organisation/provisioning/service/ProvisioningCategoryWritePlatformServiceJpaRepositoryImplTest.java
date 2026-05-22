package org.apache.fineract.organisation.provisioning.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCategoryWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProvisioningCategoryWritePlatformServiceJpaRepositoryImpl obj = new ProvisioningCategoryWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}