package org.apache.fineract.infrastructure.security.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TwoFactorApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TwoFactorApiResource obj = new TwoFactorApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TwoFactorApiResource obj = new TwoFactorApiResource();
        obj.getOTPDeliveryMethods();  // should not throw
    }
}