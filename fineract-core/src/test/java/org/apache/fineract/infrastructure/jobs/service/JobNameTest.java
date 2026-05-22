package org.apache.fineract.infrastructure.jobs.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobNameTest {

    @Test
    @DisplayName("Test JobName enum values")
    void testValues() throws Exception {
        JobName[] vals = JobName.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (JobName v : vals) {
            assertEquals(v, JobName.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (JobName v : JobName.values()) {
            assertNotNull(v.toString());
        }
    }
}