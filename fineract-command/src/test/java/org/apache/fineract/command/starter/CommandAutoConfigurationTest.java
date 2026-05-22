package org.apache.fineract.command.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandAutoConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CommandAutoConfiguration obj = new CommandAutoConfiguration();
        assertNotNull(obj);
    }
}