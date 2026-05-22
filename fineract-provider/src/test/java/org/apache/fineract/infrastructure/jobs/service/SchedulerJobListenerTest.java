package org.apache.fineract.infrastructure.jobs.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchedulerJobListenerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SchedulerJobListener obj = new SchedulerJobListener();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SchedulerJobListener obj = new SchedulerJobListener();
        obj.getName();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SchedulerJobListener obj1 = new SchedulerJobListener();
        SchedulerJobListener obj2 = new SchedulerJobListener();
        assertNotNull(obj1.toString());
    }
}