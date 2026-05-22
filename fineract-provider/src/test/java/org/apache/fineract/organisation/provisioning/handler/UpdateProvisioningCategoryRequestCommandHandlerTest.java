package org.apache.fineract.organisation.provisioning.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateProvisioningCategoryRequestCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateProvisioningCategoryRequestCommandHandler obj = new UpdateProvisioningCategoryRequestCommandHandler(null);
        assertNotNull(obj);
    }
}