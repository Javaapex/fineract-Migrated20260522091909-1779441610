package org.apache.fineract.commands.provider;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandHandlerProviderTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CommandHandlerProvider obj = new CommandHandlerProvider();
        assertNotNull(obj);
        obj.setApplicationContext(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CommandHandlerProvider obj = new CommandHandlerProvider();
        obj.getHandler();  // should not throw
    }
}