package org.apache.fineract.accounting.provisioning.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningEntryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProvisioningEntry obj = new ProvisioningEntry();
        assertNotNull(obj);
        obj.setProvisioningEntries(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProvisioningEntry obj = new ProvisioningEntry();
        obj.getLoanProductProvisioningEntries();  // should not throw
    }
}