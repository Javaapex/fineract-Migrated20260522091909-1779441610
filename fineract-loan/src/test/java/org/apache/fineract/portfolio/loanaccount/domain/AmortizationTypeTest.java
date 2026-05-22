package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AmortizationTypeTest {

    @Test
    @DisplayName("Test AmortizationType enum values")
    void testValues() throws Exception {
        AmortizationType[] vals = AmortizationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (AmortizationType v : vals) {
            assertEquals(v, AmortizationType.valueOf(v.name()));
        }
    }
}