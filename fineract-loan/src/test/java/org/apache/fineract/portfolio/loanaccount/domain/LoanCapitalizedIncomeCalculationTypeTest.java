package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCapitalizedIncomeCalculationTypeTest {

    @Test
    @DisplayName("Test LoanCapitalizedIncomeCalculationType enum values")
    void testValues() throws Exception {
        LoanCapitalizedIncomeCalculationType[] vals = LoanCapitalizedIncomeCalculationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanCapitalizedIncomeCalculationType v : vals) {
            assertEquals(v, LoanCapitalizedIncomeCalculationType.valueOf(v.name()));
        }
    }
}