package org.apache.fineract.infrastructure.core.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SecurityConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SecurityConfig obj = new SecurityConfig();
        assertNotNull(obj);
    }
}