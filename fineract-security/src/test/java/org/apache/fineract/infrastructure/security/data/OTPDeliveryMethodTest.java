package org.apache.fineract.infrastructure.security.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OTPDeliveryMethodTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OTPDeliveryMethod obj = new OTPDeliveryMethod();
        assertNotNull(obj);
    }
}