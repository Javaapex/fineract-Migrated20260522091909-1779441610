package org.apache.fineract.portfolio.interestratechart.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartSlabRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InterestRateChartSlabRepositoryWrapper obj = new InterestRateChartSlabRepositoryWrapper(null);
        assertNotNull(obj);
    }
}