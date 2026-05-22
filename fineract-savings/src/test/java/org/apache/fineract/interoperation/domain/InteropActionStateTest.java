package org.apache.fineract.interoperation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropActionStateTest {

    @Test
    @DisplayName("Test InteropActionState enum values")
    void testValues() throws Exception {
        InteropActionState[] vals = InteropActionState.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InteropActionState v : vals) {
            assertEquals(v, InteropActionState.valueOf(v.name()));
        }
    }
}