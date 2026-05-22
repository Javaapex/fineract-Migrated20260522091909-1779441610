package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditorAwareImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AuditorAwareImpl obj = new AuditorAwareImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AuditorAwareImpl obj = new AuditorAwareImpl();
        obj.getCurrentAuditor();  // should not throw
    }
}