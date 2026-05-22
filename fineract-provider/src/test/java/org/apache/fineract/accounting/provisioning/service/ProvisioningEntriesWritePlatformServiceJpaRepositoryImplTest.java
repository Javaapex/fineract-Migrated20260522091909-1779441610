package org.apache.fineract.accounting.provisioning.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningEntriesWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProvisioningEntriesWritePlatformServiceJpaRepositoryImpl obj = new ProvisioningEntriesWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}