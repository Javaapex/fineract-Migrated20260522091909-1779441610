package org.apache.fineract.infrastructure.core.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ParameterListInclusionStrategyTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ParameterListInclusionStrategy obj = new ParameterListInclusionStrategy(null);
        assertNotNull(obj);
    }
}