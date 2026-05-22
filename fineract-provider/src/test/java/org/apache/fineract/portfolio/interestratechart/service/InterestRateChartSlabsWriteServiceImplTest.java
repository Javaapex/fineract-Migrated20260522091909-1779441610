package org.apache.fineract.portfolio.interestratechart.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartSlabsWriteServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartSlabsWriteServiceImpl obj = new InterestRateChartSlabsWriteServiceImpl();
        assertNotNull(obj);
    }
}