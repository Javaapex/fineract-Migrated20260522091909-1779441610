package org.apache.fineract.accounting.provisioning.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningEntryAlreadyCreatedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProvisioningEntryAlreadyCreatedException obj = new ProvisioningEntryAlreadyCreatedException(1L, null);
        assertNotNull(obj);
    }
}