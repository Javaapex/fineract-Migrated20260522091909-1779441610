package org.apache.fineract.portfolio.interestratechart.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartSlabsCreateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartSlabsCreateCommandHandler obj = new InterestRateChartSlabsCreateCommandHandler();
        assertNotNull(obj);
    }
}