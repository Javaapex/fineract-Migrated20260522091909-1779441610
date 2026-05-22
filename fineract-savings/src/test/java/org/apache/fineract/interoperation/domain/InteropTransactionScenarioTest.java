package org.apache.fineract.interoperation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransactionScenarioTest {

    @Test
    @DisplayName("Test InteropTransactionScenario enum values")
    void testValues() throws Exception {
        InteropTransactionScenario[] vals = InteropTransactionScenario.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InteropTransactionScenario v : vals) {
            assertEquals(v, InteropTransactionScenario.valueOf(v.name()));
        }
    }
}