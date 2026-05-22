package org.apache.fineract.command.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        Command obj = new Command();
        assertNotNull(obj);
    }
}