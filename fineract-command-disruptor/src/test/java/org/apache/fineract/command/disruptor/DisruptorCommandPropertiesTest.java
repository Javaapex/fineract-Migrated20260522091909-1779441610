package org.apache.fineract.command.disruptor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DisruptorCommandPropertiesTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DisruptorCommandProperties obj = new DisruptorCommandProperties();
        assertNotNull(obj);
    }
}