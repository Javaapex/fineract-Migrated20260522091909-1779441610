package org.apache.fineract.command.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(CommandConstants.class);
        assertNotNull(CommandConstants.COMMAND_JSON_CLASS_ATTRIBUTE);
        assertNotNull(CommandConstants.COMMAND_HTTP_HEADER_REQUEST_ID);
        assertNotNull(CommandConstants.COMMAND_HTTP_HEADER_TENANT_ID);
        assertNotNull(CommandConstants.COMMAND_HTTP_HEADER_IP);
        assertNotNull(CommandConstants.COMMAND_HOOK_ORDER_HEADERS);
        assertNotNull(CommandConstants.COMMAND_HOOK_ORDER_TIMESTAMP);
        assertNotNull(CommandConstants.COMMAND_HOOK_ORDER_USERNAME);
    }
}