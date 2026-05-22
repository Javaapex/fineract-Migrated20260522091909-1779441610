package org.apache.fineract.command.audit.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditCommandAutoConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuditCommandAutoConfiguration obj = new AuditCommandAutoConfiguration();
        assertNotNull(obj);
    }
}