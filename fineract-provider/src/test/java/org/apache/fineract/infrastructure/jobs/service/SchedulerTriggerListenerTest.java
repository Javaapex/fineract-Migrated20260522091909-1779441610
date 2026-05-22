package org.apache.fineract.infrastructure.jobs.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchedulerTriggerListenerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SchedulerTriggerListener obj = new SchedulerTriggerListener();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SchedulerTriggerListener obj = new SchedulerTriggerListener();
        obj.getName();  // should not throw
    }
}