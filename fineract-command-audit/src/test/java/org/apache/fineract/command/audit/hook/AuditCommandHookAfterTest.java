package org.apache.fineract.command.audit.hook;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditCommandHookAfterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuditCommandHookAfter obj = new AuditCommandHookAfter();
        assertNotNull(obj);
    }
}