package org.apache.fineract.commands.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandsConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CommandsConfiguration obj = new CommandsConfiguration();
        assertNotNull(obj);
    }
}