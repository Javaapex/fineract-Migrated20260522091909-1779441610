package org.apache.fineract.interoperation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropAmountTypeTest {

    @Test
    @DisplayName("Test InteropAmountType enum values")
    void testValues() throws Exception {
        InteropAmountType[] vals = InteropAmountType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InteropAmountType v : vals) {
            assertEquals(v, InteropAmountType.valueOf(v.name()));
        }
    }
}