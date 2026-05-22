package org.apache.fineract.accounting.provisioning.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningEntryDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProvisioningEntryData obj = new ProvisioningEntryData();
        assertNotNull(obj);
    }
}