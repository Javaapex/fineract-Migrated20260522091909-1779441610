package org.apache.fineract.organisation.provisioning.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCriteriaApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProvisioningCriteriaApiResource obj = new ProvisioningCriteriaApiResource();
        assertNotNull(obj);
    }
}