package org.apache.fineract.portfolio.interestratechart.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartDropdownReadServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartDropdownReadServiceImpl obj = new InterestRateChartDropdownReadServiceImpl();
        assertNotNull(obj);
    }
}