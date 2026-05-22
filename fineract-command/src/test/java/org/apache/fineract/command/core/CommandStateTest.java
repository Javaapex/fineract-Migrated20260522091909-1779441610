package org.apache.fineract.command.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandStateTest {

    @Test
    @DisplayName("Test CommandState enum values")
    void testValues() throws Exception {
        CommandState[] vals = CommandState.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CommandState v : vals) {
            assertEquals(v, CommandState.valueOf(v.name()));
        }
    }
}