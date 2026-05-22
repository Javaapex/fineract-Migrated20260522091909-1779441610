package org.apache.fineract.infrastructure.jobs.service.aggregationjob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryAggregationSummaryDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JournalEntryAggregationSummaryData obj = new JournalEntryAggregationSummaryData();
        assertNotNull(obj);
    }
}