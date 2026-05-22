package org.apache.fineract.portfolio.interestratechart.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartCreateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartCreateRequest obj = new InterestRateChartCreateRequest();
        assertNotNull(obj);
    }
}