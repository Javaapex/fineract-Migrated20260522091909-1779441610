package org.apache.fineract.infrastructure.jobs.service.aggregationjob;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryAggregationJobConstantTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(JournalEntryAggregationJobConstant.class);
        assertNotNull(JournalEntryAggregationJobConstant.CONTINUE_JOB_EXECUTION);
        assertNotNull(JournalEntryAggregationJobConstant.NO_OP_EXECUTION);
        assertNotNull(JournalEntryAggregationJobConstant.JOURNAL_ENTRY_AGGREGATION_JOB_NAME);
        assertNotNull(JournalEntryAggregationJobConstant.JOB_SUMMARY_STEP_NAME);
        assertNotNull(JournalEntryAggregationJobConstant.JOB_TRACKING_STEP_NAME);
        assertNotNull(JournalEntryAggregationJobConstant.AGGREGATED_ON_DATE);
        assertNotNull(JournalEntryAggregationJobConstant.AGGREGATED_ON_DATE_FROM);
        assertNotNull(JournalEntryAggregationJobConstant.AGGREGATED_ON_DATE_TO);
        assertNotNull(JournalEntryAggregationJobConstant.LAST_AGGREGATED_ON_DATE);
    }
}