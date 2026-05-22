package org.apache.fineract.portfolio.interestratechart.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartSlabsDeleteCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartSlabsDeleteCommandHandler obj = new InterestRateChartSlabsDeleteCommandHandler();
        assertNotNull(obj);
    }
}