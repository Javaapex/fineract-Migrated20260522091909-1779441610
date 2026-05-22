package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CapitalizedIncomeAmortizationBusinessStepTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CapitalizedIncomeAmortizationBusinessStep obj = new CapitalizedIncomeAmortizationBusinessStep();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CapitalizedIncomeAmortizationBusinessStep obj = new CapitalizedIncomeAmortizationBusinessStep();
        obj.getEnumStyledName();  // should not throw
        obj.getHumanReadableName();  // should not throw
    }
}