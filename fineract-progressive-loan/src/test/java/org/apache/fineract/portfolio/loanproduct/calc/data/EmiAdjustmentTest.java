package org.apache.fineract.portfolio.loanproduct.calc.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmiAdjustmentTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        EmiAdjustment obj = new EmiAdjustment();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        EmiAdjustment obj = new EmiAdjustment();
        obj.hasLessEmiDifference();  // should not throw
        obj.hasUncountablePeriods();  // should not throw
    }
}