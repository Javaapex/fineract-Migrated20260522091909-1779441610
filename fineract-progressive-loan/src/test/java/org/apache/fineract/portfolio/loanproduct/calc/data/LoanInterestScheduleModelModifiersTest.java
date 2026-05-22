package org.apache.fineract.portfolio.loanproduct.calc.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanInterestScheduleModelModifiersTest {

    @Test
    @DisplayName("Test LoanInterestScheduleModelModifiers enum values")
    void testValues() throws Exception {
        LoanInterestScheduleModelModifiers[] vals = LoanInterestScheduleModelModifiers.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanInterestScheduleModelModifiers v : vals) {
            assertEquals(v, LoanInterestScheduleModelModifiers.valueOf(v.name()));
        }
    }
}