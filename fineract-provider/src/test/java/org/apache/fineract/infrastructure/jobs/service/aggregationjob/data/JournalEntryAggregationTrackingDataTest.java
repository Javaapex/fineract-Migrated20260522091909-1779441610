package org.apache.fineract.infrastructure.jobs.service.aggregationjob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryAggregationTrackingDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JournalEntryAggregationTrackingData obj = new JournalEntryAggregationTrackingData();
        assertNotNull(obj);
    }
}