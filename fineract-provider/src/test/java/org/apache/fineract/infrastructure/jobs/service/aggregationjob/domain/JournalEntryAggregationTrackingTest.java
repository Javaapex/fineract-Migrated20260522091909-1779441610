package org.apache.fineract.infrastructure.jobs.service.aggregationjob.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryAggregationTrackingTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JournalEntryAggregationTracking obj = new JournalEntryAggregationTracking();
        assertNotNull(obj);
    }
}