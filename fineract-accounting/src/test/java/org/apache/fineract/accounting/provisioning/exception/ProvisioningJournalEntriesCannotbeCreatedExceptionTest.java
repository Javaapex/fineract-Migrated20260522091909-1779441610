package org.apache.fineract.accounting.provisioning.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningJournalEntriesCannotbeCreatedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProvisioningJournalEntriesCannotbeCreatedException obj = new ProvisioningJournalEntriesCannotbeCreatedException(null, null);
        assertNotNull(obj);
    }
}