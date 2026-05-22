package org.apache.fineract.accounting.provisioning.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisionEntryRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProvisionEntryRequest obj = new ProvisionEntryRequest();
        assertNotNull(obj);
    }
}