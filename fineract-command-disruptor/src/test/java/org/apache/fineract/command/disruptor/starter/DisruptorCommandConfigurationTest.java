package org.apache.fineract.command.disruptor.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DisruptorCommandConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DisruptorCommandConfiguration obj = new DisruptorCommandConfiguration();
        assertNotNull(obj);
    }
}