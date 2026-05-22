package org.apache.fineract.infrastructure.core.diagnostics.performance.sampling.output;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SamplingSchedulerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SamplingScheduler obj = new SamplingScheduler();
        assertNotNull(obj);
    }
}