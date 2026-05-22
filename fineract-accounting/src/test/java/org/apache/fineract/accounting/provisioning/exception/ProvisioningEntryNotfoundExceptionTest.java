package org.apache.fineract.accounting.provisioning.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningEntryNotfoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProvisioningEntryNotfoundException obj = new ProvisioningEntryNotfoundException(1L);
        assertNotNull(obj);
    }
}