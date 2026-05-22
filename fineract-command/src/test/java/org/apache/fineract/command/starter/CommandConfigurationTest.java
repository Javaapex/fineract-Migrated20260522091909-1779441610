package org.apache.fineract.command.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CommandConfiguration obj = new CommandConfiguration();
        assertNotNull(obj);
    }
}