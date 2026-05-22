package org.apache.fineract.infrastructure.jobs.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchedulerStopListenerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SchedulerStopListener obj = new SchedulerStopListener(null);
        assertNotNull(obj);
        obj.getName();
    }
}