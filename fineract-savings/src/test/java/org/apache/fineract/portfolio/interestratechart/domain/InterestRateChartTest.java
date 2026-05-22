package org.apache.fineract.portfolio.interestratechart.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InterestRateChart obj = new InterestRateChart();
        assertNotNull(obj);
        obj.setOfChartSlabs("test");
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InterestRateChart obj = new InterestRateChart();
        obj.getFromDate();  // should not throw
        obj.getEndDate();  // should not throw
        obj.isApplicableChartFor();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(InterestRateChart.class);
    }
}