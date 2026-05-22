package org.apache.fineract.infrastructure.creditbureau.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauConfigurationsTest {

    @Test
    @DisplayName("Test CreditBureauConfigurations enum values")
    void testValues() throws Exception {
        CreditBureauConfigurations[] vals = CreditBureauConfigurations.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CreditBureauConfigurations v : vals) {
            assertEquals(v, CreditBureauConfigurations.valueOf(v.name()));
        }
    }
}