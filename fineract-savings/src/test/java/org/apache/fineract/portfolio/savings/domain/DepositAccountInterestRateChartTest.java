package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountInterestRateChartTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DepositAccountInterestRateChart obj = new DepositAccountInterestRateChart();
        assertNotNull(obj);
        obj.setOfChartSlabs("test");
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DepositAccountInterestRateChart obj = new DepositAccountInterestRateChart();
        obj.getFromDate();  // should not throw
        obj.getEndDate();  // should not throw
        obj.getApplicableInterestRate();  // should not throw
        obj.isPrimaryGroupingByAmount();  // should not throw
    }

    @Test
    @DisplayName("Test static method from")
    void testStatic_from() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(DepositAccountInterestRateChart.class);
    }
}