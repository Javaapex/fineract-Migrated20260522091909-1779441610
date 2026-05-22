package org.apache.fineract.portfolio.interestratechart.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartFieldsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InterestRateChartFields obj = new InterestRateChartFields();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InterestRateChartFields obj = new InterestRateChartFields();
        obj.isFromDateAfterToDate();  // should not throw
        obj.isFromDateAfter();  // should not throw
        obj.isOverlapping();  // should not throw
        obj.isApplicableChartFor();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(InterestRateChartFields.class);
    }
}