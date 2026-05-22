package org.apache.fineract.portfolio.interestratechart.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InterestRateChartRepositoryWrapper obj = new InterestRateChartRepositoryWrapper(null);
        assertNotNull(obj);
    }
}