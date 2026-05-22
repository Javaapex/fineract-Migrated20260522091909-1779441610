package org.apache.fineract.command.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandPolicyExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CommandPolicyException obj = new CommandPolicyException(null, "test");
        assertNotNull(obj);
    }
}