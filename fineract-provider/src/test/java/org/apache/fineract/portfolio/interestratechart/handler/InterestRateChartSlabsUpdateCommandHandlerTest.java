package org.apache.fineract.portfolio.interestratechart.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartSlabsUpdateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartSlabsUpdateCommandHandler obj = new InterestRateChartSlabsUpdateCommandHandler();
        assertNotNull(obj);
    }
}