package org.apache.fineract.infrastructure.core.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ParameterListExclusionStrategyTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ParameterListExclusionStrategy obj = new ParameterListExclusionStrategy(null);
        assertNotNull(obj);
    }
}