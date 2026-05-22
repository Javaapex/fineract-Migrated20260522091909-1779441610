package org.apache.fineract.infrastructure.core.diagnostics.performance.sampling.support;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SamplingEnabledConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SamplingEnabledCondition obj = new SamplingEnabledCondition();
        assertNotNull(obj);
    }
}