package org.apache.fineract.portfolio.delinquency.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyActionTest {

    @Test
    @DisplayName("Test DelinquencyAction enum values")
    void testValues() throws Exception {
        DelinquencyAction[] vals = DelinquencyAction.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DelinquencyAction v : vals) {
            assertEquals(v, DelinquencyAction.valueOf(v.name()));
        }
    }
}