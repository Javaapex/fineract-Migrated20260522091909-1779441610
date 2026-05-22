package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanBuyDownFeeIncomeTypeTest {

    @Test
    @DisplayName("Test LoanBuyDownFeeIncomeType enum values")
    void testValues() throws Exception {
        LoanBuyDownFeeIncomeType[] vals = LoanBuyDownFeeIncomeType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanBuyDownFeeIncomeType v : vals) {
            assertEquals(v, LoanBuyDownFeeIncomeType.valueOf(v.name()));
        }
    }
}