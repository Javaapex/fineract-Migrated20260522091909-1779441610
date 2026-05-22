package org.apache.fineract.batch.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandHandlerRegistryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CommandHandlerRegistry obj = new CommandHandlerRegistry();
        assertNotNull(obj);
    }
}