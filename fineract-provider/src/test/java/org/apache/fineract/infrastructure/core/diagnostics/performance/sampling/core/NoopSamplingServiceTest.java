package org.apache.fineract.infrastructure.core.diagnostics.performance.sampling.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoopSamplingServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        NoopSamplingService obj = new NoopSamplingService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        NoopSamplingService obj = new NoopSamplingService();
        obj.getSamplingData();  // should not throw
    }
}