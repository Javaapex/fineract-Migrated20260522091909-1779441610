package org.apache.fineract.organisation.provisioning.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCategoryCannotBeDeletedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProvisioningCategoryCannotBeDeletedException obj = new ProvisioningCategoryCannotBeDeletedException(null, null, null);
        assertNotNull(obj);
    }
}