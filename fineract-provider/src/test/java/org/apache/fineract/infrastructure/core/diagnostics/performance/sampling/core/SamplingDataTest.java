package org.apache.fineract.infrastructure.core.diagnostics.performance.sampling.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SamplingDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SamplingData obj = new SamplingData(new java.util.HashMap<>(), new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}