package org.apache.fineract.organisation.provisioning.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteProvisioningCriteriaRequestCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteProvisioningCriteriaRequestCommandHandler obj = new DeleteProvisioningCriteriaRequestCommandHandler(null);
        assertNotNull(obj);
    }
}