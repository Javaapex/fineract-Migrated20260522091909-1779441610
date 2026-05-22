package org.apache.fineract.command.audit.hook;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditCommandHookBeforeTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuditCommandHookBefore obj = new AuditCommandHookBefore();
        assertNotNull(obj);
    }
}