package org.apache.fineract.command.implementation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SynchronousCommandDispatcherTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SynchronousCommandDispatcher obj = new SynchronousCommandDispatcher();
        assertNotNull(obj);
    }
}