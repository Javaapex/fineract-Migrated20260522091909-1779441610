package org.apache.fineract.organisation.provisioning.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCriteriaCannotBeCreatedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProvisioningCriteriaCannotBeCreatedException obj = new ProvisioningCriteriaCannotBeCreatedException("test", "test", null);
        assertNotNull(obj);
    }
}