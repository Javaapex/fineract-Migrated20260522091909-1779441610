package org.apache.fineract.organisation.provisioning.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCriteriaReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProvisioningCriteriaReadPlatformServiceImpl obj = new ProvisioningCriteriaReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}