package org.apache.fineract.infrastructure.security.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantAwareBasicAuthenticationFilterTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TenantAwareBasicAuthenticationFilter obj = new TenantAwareBasicAuthenticationFilter(null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}