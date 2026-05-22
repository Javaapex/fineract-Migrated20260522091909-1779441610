package org.apache.fineract.organisation.provisioning.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCriteriaCannotBeDeletedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProvisioningCriteriaCannotBeDeletedException obj = new ProvisioningCriteriaCannotBeDeletedException(1L);
        assertNotNull(obj);
    }
}