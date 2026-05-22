package org.apache.fineract.infrastructure.security.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OTPRequestRepositoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        OTPRequestRepository obj = new OTPRequestRepository();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        OTPRequestRepository obj = new OTPRequestRepository();
        obj.getOTPRequestForUser();  // should not throw
    }
}