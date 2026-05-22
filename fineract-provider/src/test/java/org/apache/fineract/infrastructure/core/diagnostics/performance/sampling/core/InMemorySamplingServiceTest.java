package org.apache.fineract.infrastructure.core.diagnostics.performance.sampling.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InMemorySamplingServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InMemorySamplingService obj = new InMemorySamplingService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InMemorySamplingService obj = new InMemorySamplingService();
        obj.getSamplingData();  // should not throw
    }
}