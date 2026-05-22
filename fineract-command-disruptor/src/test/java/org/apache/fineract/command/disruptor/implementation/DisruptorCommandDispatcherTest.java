package org.apache.fineract.command.disruptor.implementation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DisruptorCommandDispatcherTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DisruptorCommandDispatcher obj = new DisruptorCommandDispatcher();
        assertNotNull(obj);
    }
}