package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanBuyDownFeeStrategyTest {

    @Test
    @DisplayName("Test LoanBuyDownFeeStrategy enum values")
    void testValues() throws Exception {
        LoanBuyDownFeeStrategy[] vals = LoanBuyDownFeeStrategy.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanBuyDownFeeStrategy v : vals) {
            assertEquals(v, LoanBuyDownFeeStrategy.valueOf(v.name()));
        }
    }
}