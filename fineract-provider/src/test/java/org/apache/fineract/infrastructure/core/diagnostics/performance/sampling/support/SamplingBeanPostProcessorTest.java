package org.apache.fineract.infrastructure.core.diagnostics.performance.sampling.support;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SamplingBeanPostProcessorTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SamplingBeanPostProcessor obj = new SamplingBeanPostProcessor();
        assertNotNull(obj);
        obj.setSamplingServiceFactory(null);
        obj.setSamplingConfiguration(null);
    }
}