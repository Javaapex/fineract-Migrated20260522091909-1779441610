package org.apache.fineract.portfolio.interestratechart.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartUpdateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartUpdateResponse obj = new InterestRateChartUpdateResponse();
        assertNotNull(obj);
    }
}