package org.apache.fineract.infrastructure.core.aop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FlushModeAspectTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FlushModeAspect obj = new FlushModeAspect();
        assertNotNull(obj);
    }
}