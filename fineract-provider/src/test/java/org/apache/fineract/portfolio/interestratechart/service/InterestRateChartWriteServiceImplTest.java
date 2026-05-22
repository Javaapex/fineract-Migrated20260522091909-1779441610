package org.apache.fineract.portfolio.interestratechart.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartWriteServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartWriteServiceImpl obj = new InterestRateChartWriteServiceImpl();
        assertNotNull(obj);
    }
}