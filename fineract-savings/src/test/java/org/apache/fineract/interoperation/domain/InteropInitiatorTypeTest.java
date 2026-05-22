package org.apache.fineract.interoperation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropInitiatorTypeTest {

    @Test
    @DisplayName("Test InteropInitiatorType enum values")
    void testValues() throws Exception {
        InteropInitiatorType[] vals = InteropInitiatorType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InteropInitiatorType v : vals) {
            assertEquals(v, InteropInitiatorType.valueOf(v.name()));
        }
    }
}