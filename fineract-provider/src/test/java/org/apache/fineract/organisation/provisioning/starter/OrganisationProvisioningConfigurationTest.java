package org.apache.fineract.organisation.provisioning.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationProvisioningConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OrganisationProvisioningConfiguration obj = new OrganisationProvisioningConfiguration();
        assertNotNull(obj);
    }
}