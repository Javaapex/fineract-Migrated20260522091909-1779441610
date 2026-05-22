package org.apache.fineract.accounting.provisioning.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoProvisioningCriteriaDefinitionFoundTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoProvisioningCriteriaDefinitionFound obj = new NoProvisioningCriteriaDefinitionFound();
        assertNotNull(obj);
    }
}