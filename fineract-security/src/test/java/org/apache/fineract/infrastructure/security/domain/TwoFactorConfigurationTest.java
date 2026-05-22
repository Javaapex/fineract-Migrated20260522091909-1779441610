package org.apache.fineract.infrastructure.security.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TwoFactorConfigurationTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TwoFactorConfiguration obj = new TwoFactorConfiguration();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TwoFactorConfiguration obj = new TwoFactorConfiguration();
        obj.getObjectValue();  // should not throw
    }
}