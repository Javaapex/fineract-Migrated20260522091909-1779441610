package org.apache.fineract.portfolio.interestratechart.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartUpdateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartUpdateRequest obj = new InterestRateChartUpdateRequest();
        assertNotNull(obj);
    }
}