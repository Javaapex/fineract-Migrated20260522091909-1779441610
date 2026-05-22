package org.apache.fineract.organisation.provisioning.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateProvisioningCategoryRequestCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateProvisioningCategoryRequestCommandHandler obj = new CreateProvisioningCategoryRequestCommandHandler(null);
        assertNotNull(obj);
    }
}