package org.apache.fineract.portfolio.interestratechart.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartCreateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartCreateCommandHandler obj = new InterestRateChartCreateCommandHandler();
        assertNotNull(obj);
    }
}