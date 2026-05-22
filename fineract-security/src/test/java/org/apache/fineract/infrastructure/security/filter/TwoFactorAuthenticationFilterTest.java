package org.apache.fineract.infrastructure.security.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TwoFactorAuthenticationFilterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TwoFactorAuthenticationFilter obj = new TwoFactorAuthenticationFilter();
        assertNotNull(obj);
    }
}