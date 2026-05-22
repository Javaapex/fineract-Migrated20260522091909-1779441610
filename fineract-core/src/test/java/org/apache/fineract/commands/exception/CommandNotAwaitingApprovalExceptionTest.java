package org.apache.fineract.commands.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandNotAwaitingApprovalExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CommandNotAwaitingApprovalException obj = new CommandNotAwaitingApprovalException(null);
        assertNotNull(obj);
    }
}