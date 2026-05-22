package org.apache.fineract.command.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandPropertiesTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CommandProperties obj = new CommandProperties();
        assertNotNull(obj);
    }
}