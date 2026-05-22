package org.apache.fineract.infrastructure.core.diagnostics.performance.sampling.support;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SamplingMethodInterceptorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SamplingMethodInterceptor obj = new SamplingMethodInterceptor();
        assertNotNull(obj);
    }
}