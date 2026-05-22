package org.apache.fineract.command.audit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditCommandConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(AuditCommandConstants.class);
        assertNotNull(AuditCommandConstants.COMMAND_HOOK_AUDIT_BEFORE);
        assertNotNull(AuditCommandConstants.COMMAND_HOOK_AUDIT_AFTER);
        assertNotNull(AuditCommandConstants.COMMAND_HOOK_AUDIT_ERROR);
    }
}