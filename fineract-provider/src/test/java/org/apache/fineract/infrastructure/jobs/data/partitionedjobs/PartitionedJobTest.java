package org.apache.fineract.infrastructure.jobs.data.partitionedjobs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PartitionedJobTest {

    @Test
    @DisplayName("Test PartitionedJob enum values")
    void testValues() throws Exception {
        PartitionedJob[] vals = PartitionedJob.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (PartitionedJob v : vals) {
            assertEquals(v, PartitionedJob.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test existsByJobName")
    void test_existsByJobName() throws Exception {
        for (PartitionedJob v : PartitionedJob.values()) {
            assertNotNull(v.existsByJobName());
        }
    }
}