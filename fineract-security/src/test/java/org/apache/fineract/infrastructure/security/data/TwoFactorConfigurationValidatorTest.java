package org.apache.fineract.infrastructure.security.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TwoFactorConfigurationValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TwoFactorConfigurationValidator obj = new TwoFactorConfigurationValidator(null);
        assertNotNull(obj);
    }
}