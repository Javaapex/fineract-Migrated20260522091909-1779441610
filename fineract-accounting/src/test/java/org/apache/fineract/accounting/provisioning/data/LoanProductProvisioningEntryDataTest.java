package org.apache.fineract.accounting.provisioning.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductProvisioningEntryDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanProductProvisioningEntryData obj = new LoanProductProvisioningEntryData();
        assertNotNull(obj);
    }
}