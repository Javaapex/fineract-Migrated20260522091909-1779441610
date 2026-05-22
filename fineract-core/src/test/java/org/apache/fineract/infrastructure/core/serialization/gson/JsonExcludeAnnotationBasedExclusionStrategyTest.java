package org.apache.fineract.infrastructure.core.serialization.gson;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JsonExcludeAnnotationBasedExclusionStrategyTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JsonExcludeAnnotationBasedExclusionStrategy obj = new JsonExcludeAnnotationBasedExclusionStrategy();
        assertNotNull(obj);
    }
}