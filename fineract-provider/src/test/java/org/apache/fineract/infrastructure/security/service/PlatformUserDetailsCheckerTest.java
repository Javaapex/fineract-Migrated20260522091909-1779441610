package org.apache.fineract.infrastructure.security.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PlatformUserDetailsCheckerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PlatformUserDetailsChecker obj = new PlatformUserDetailsChecker();
        assertNotNull(obj);
    }
}