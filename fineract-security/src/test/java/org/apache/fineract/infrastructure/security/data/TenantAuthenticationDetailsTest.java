package org.apache.fineract.infrastructure.security.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantAuthenticationDetailsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TenantAuthenticationDetails obj = new TenantAuthenticationDetails();
        assertNotNull(obj);
    }
}