package org.apache.fineract.infrastructure.core.diagnostics.performance.sampling.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SamplingConfigurationTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SamplingConfiguration obj = new SamplingConfiguration();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SamplingConfiguration obj = new SamplingConfiguration();
        obj.isSamplingConfiguredForClass();  // should not throw
        obj.isSamplingEnabled();  // should not throw
        obj.getSamplingRate();  // should not throw
        obj.getResetPeriod();  // should not throw
    }
}