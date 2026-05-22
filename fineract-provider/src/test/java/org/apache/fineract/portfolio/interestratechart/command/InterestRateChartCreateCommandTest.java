package org.apache.fineract.portfolio.interestratechart.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartCreateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartCreateCommand obj = new InterestRateChartCreateCommand();
        assertNotNull(obj);
    }
}