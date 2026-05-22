package org.apache.fineract.infrastructure.security.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantAwareAuthenticationFilterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TenantAwareAuthenticationFilter obj = new TenantAwareAuthenticationFilter();
        assertNotNull(obj);
    }
}