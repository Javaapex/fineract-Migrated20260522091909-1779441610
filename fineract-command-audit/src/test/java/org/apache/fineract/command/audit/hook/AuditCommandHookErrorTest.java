package org.apache.fineract.command.audit.hook;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditCommandHookErrorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuditCommandHookError obj = new AuditCommandHookError();
        assertNotNull(obj);
    }
}