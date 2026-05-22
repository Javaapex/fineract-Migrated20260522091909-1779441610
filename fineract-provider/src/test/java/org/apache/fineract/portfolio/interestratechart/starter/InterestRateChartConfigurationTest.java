package org.apache.fineract.portfolio.interestratechart.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartConfiguration obj = new InterestRateChartConfiguration();
        assertNotNull(obj);
    }
}