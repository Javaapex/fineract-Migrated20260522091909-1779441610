package org.apache.fineract.organisation.provisioning.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateProvisioningCriteriaRequestCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateProvisioningCriteriaRequestCommandHandler obj = new UpdateProvisioningCriteriaRequestCommandHandler(null);
        assertNotNull(obj);
    }
}