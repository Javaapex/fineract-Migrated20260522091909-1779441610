package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCapitalizedIncomeStrategyTest {

    @Test
    @DisplayName("Test LoanCapitalizedIncomeStrategy enum values")
    void testValues() throws Exception {
        LoanCapitalizedIncomeStrategy[] vals = LoanCapitalizedIncomeStrategy.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanCapitalizedIncomeStrategy v : vals) {
            assertEquals(v, LoanCapitalizedIncomeStrategy.valueOf(v.name()));
        }
    }
}