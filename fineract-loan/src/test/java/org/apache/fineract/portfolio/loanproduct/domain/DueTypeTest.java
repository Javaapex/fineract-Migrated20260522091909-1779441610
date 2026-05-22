package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DueTypeTest {

    @Test
    @DisplayName("Test DueType enum values")
    void testValues() throws Exception {
        DueType[] vals = DueType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DueType v : vals) {
            assertEquals(v, DueType.valueOf(v.name()));
        }
    }
}