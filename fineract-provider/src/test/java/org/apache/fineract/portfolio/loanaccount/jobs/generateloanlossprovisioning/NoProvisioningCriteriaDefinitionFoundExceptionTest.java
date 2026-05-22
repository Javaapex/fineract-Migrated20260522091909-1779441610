package org.apache.fineract.portfolio.loanaccount.jobs.generateloanlossprovisioning;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoProvisioningCriteriaDefinitionFoundExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoProvisioningCriteriaDefinitionFoundException obj = new NoProvisioningCriteriaDefinitionFoundException();
        assertNotNull(obj);
    }
}