package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanEventTest {

    @Test
    @DisplayName("Test LoanEvent enum values")
    void testValues() throws Exception {
        LoanEvent[] vals = LoanEvent.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanEvent v : vals) {
            assertEquals(v, LoanEvent.valueOf(v.name()));
        }
    }
}