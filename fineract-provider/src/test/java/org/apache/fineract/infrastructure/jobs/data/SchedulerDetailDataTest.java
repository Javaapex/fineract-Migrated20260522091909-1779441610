package org.apache.fineract.infrastructure.jobs.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchedulerDetailDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SchedulerDetailData obj = new SchedulerDetailData();
        assertNotNull(obj);
    }
}