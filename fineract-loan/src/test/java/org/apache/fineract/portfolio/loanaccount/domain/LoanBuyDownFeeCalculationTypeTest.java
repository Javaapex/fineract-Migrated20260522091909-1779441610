package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanBuyDownFeeCalculationTypeTest {

    @Test
    @DisplayName("Test LoanBuyDownFeeCalculationType enum values")
    void testValues() throws Exception {
        LoanBuyDownFeeCalculationType[] vals = LoanBuyDownFeeCalculationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanBuyDownFeeCalculationType v : vals) {
            assertEquals(v, LoanBuyDownFeeCalculationType.valueOf(v.name()));
        }
    }
}