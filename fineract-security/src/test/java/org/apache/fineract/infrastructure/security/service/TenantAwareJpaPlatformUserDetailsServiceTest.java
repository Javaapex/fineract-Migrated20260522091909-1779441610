package org.apache.fineract.infrastructure.security.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantAwareJpaPlatformUserDetailsServiceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TenantAwareJpaPlatformUserDetailsService obj = new TenantAwareJpaPlatformUserDetailsService();
        assertNotNull(obj);
    }
}