package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCapitalizedIncomeTypeTest {

    @Test
    @DisplayName("Test LoanCapitalizedIncomeType enum values")
    void testValues() throws Exception {
        LoanCapitalizedIncomeType[] vals = LoanCapitalizedIncomeType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanCapitalizedIncomeType v : vals) {
            assertEquals(v, LoanCapitalizedIncomeType.valueOf(v.name()));
        }
    }
}