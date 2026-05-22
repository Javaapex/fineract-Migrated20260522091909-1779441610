package org.apache.fineract.infrastructure.hooks.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookDeleteCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookDeleteCommand obj = new HookDeleteCommand();
        assertNotNull(obj);
    }
}