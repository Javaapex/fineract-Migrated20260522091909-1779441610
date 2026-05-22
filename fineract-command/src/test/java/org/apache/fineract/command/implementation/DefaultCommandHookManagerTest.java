package org.apache.fineract.command.implementation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultCommandHookManagerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultCommandHookManager obj = new DefaultCommandHookManager();
        assertNotNull(obj);
    }
}