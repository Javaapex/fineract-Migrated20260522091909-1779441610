package org.apache.fineract.infrastructure.security.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OTPDeliveryMethodInvalidExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OTPDeliveryMethodInvalidException obj = new OTPDeliveryMethodInvalidException();
        assertNotNull(obj);
    }
}