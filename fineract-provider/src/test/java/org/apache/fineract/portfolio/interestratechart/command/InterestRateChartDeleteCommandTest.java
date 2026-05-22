package org.apache.fineract.portfolio.interestratechart.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartDeleteCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartDeleteCommand obj = new InterestRateChartDeleteCommand();
        assertNotNull(obj);
    }
}