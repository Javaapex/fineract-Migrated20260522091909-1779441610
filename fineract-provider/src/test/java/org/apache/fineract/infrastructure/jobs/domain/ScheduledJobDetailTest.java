package org.apache.fineract.infrastructure.jobs.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScheduledJobDetailTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ScheduledJobDetail obj = new ScheduledJobDetail();
        assertNotNull(obj);
    }
}