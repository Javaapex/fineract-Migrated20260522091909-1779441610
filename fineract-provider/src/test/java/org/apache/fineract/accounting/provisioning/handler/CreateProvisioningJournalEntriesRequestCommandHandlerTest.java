package org.apache.fineract.accounting.provisioning.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateProvisioningJournalEntriesRequestCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateProvisioningJournalEntriesRequestCommandHandler obj = new CreateProvisioningJournalEntriesRequestCommandHandler();
        assertNotNull(obj);
    }
}