package org.apache.fineract.accounting.provisioning.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingProvisioningConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingProvisioningConfiguration obj = new AccountingProvisioningConfiguration();
        assertNotNull(obj);
    }
}