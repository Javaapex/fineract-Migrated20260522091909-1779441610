package org.apache.fineract.portfolio.interestratechart.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartSlabsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartSlabsApiResource obj = new InterestRateChartSlabsApiResource();
        assertNotNull(obj);
    }
}