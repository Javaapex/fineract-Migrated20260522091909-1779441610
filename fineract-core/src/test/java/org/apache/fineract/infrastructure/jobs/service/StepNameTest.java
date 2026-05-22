package org.apache.fineract.infrastructure.jobs.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StepNameTest {

    @Test
    @DisplayName("Test StepName enum values")
    void testValues() throws Exception {
        StepName[] vals = StepName.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (StepName v : vals) {
            assertEquals(v, StepName.valueOf(v.name()));
        }
    }
}