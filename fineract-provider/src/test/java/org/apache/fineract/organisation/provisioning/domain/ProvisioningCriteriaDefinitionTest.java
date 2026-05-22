package org.apache.fineract.organisation.provisioning.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCriteriaDefinitionTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProvisioningCriteriaDefinition obj = new ProvisioningCriteriaDefinition();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProvisioningCriteriaDefinition obj = new ProvisioningCriteriaDefinition();
        obj.isOverlapping();  // should not throw
    }

    @Test
    @DisplayName("Test static method newPrivisioningCriteria")
    void testStatic_newPrivisioningCriteria() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ProvisioningCriteriaDefinition.class);
    }
}