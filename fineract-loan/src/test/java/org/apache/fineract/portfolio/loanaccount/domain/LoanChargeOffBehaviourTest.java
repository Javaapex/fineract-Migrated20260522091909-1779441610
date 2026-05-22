package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeOffBehaviourTest {

    @Test
    @DisplayName("Test LoanChargeOffBehaviour enum values")
    void testValues() throws Exception {
        LoanChargeOffBehaviour[] vals = LoanChargeOffBehaviour.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanChargeOffBehaviour v : vals) {
            assertEquals(v, LoanChargeOffBehaviour.valueOf(v.name()));
        }
    }
}