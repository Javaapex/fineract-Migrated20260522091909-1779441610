package org.apache.fineract.portfolio.interestratechart.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartDeleteRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartDeleteRequest obj = new InterestRateChartDeleteRequest();
        assertNotNull(obj);
    }
}