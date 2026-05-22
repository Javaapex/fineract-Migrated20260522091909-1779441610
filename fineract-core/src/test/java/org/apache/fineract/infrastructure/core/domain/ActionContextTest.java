package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ActionContextTest {

    @Test
    @DisplayName("Test ActionContext enum values")
    void testValues() throws Exception {
        ActionContext[] vals = ActionContext.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ActionContext v : vals) {
            assertEquals(v, ActionContext.valueOf(v.name()));
        }
    }
}