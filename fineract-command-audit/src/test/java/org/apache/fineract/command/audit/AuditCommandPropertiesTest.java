package org.apache.fineract.command.audit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditCommandPropertiesTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuditCommandProperties obj = new AuditCommandProperties();
        assertNotNull(obj);
    }
}