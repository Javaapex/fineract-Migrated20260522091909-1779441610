package org.apache.fineract.accounting.provisioning.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningEntriesApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProvisioningEntriesApiResource obj = new ProvisioningEntriesApiResource();
        assertNotNull(obj);
    }
}