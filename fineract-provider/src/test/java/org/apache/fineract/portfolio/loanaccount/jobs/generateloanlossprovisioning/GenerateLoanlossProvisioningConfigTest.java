package org.apache.fineract.portfolio.loanaccount.jobs.generateloanlossprovisioning;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GenerateLoanlossProvisioningConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GenerateLoanlossProvisioningConfig obj = new GenerateLoanlossProvisioningConfig();
        assertNotNull(obj);
    }
}