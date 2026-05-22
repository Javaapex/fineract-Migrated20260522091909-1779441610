package org.apache.fineract.infrastructure.core.diagnostics.performance.sampling.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SamplingServiceFactoryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SamplingServiceFactory obj = new SamplingServiceFactory();
        assertNotNull(obj);
    }
}