package org.apache.fineract.infrastructure.hooks.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookCreateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookCreateCommand obj = new HookCreateCommand();
        assertNotNull(obj);
    }
}