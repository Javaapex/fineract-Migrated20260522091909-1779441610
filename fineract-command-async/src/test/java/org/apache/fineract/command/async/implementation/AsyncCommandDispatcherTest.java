package org.apache.fineract.command.async.implementation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AsyncCommandDispatcherTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AsyncCommandDispatcher obj = new AsyncCommandDispatcher();
        assertNotNull(obj);
    }
}