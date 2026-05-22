package org.apache.fineract.organisation.provisioning.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCriteriaTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProvisioningCriteria obj = new ProvisioningCriteria();
        assertNotNull(obj);
        obj.setCriteriaName("test");
        assertEquals("test", obj.getCriteriaName());
        obj.setProvisioningCriteriaDefinitions(new java.util.HashSet<>());
        obj.setLoanProductProvisioningCriteria(new java.util.HashSet<>());
    }
}