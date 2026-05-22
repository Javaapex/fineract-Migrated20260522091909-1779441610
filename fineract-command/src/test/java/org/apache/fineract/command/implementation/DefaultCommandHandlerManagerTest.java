package org.apache.fineract.command.implementation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultCommandHandlerManagerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultCommandHandlerManager obj = new DefaultCommandHandlerManager();
        assertNotNull(obj);
    }
}