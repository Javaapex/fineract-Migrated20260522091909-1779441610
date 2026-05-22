package org.apache.fineract.organisation.provisioning.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCriteriaNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProvisioningCriteriaNotFoundException obj = new ProvisioningCriteriaNotFoundException(null);
        assertNotNull(obj);
    }
}