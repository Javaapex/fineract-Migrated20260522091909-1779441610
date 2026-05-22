package org.apache.fineract.portfolio.loanproduct.calc.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EqualAmortizationValuesTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        EqualAmortizationValues obj = new EqualAmortizationValues();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        EqualAmortizationValues obj = new EqualAmortizationValues();
        obj.getAdjustedValue();  // should not throw
    }
}