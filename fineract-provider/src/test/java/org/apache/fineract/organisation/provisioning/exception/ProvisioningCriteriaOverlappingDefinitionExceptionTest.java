package org.apache.fineract.organisation.provisioning.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCriteriaOverlappingDefinitionExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProvisioningCriteriaOverlappingDefinitionException obj = new ProvisioningCriteriaOverlappingDefinitionException();
        assertNotNull(obj);
    }
}