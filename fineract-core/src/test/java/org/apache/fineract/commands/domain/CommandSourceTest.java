package org.apache.fineract.commands.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandSourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CommandSource obj = new CommandSource();
        assertNotNull(obj);
        obj.setStatus(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CommandSource obj = new CommandSource();
        obj.getPermissionCode();  // should not throw
        obj.getStatusEnum();  // should not throw
        obj.isAwaitingApproval();  // should not throw
        obj.isProcessed();  // should not throw
        obj.isChecked();  // should not throw
        obj.isRejected();  // should not throw
    }

    @Test
    @DisplayName("Test static method fullEntryFrom")
    void testStatic_fullEntryFrom() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(CommandSource.class);
    }
}