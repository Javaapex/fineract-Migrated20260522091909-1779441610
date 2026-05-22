package org.apache.fineract.portfolio.interestratechart.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestRateChartsApiResource obj = new InterestRateChartsApiResource();
        assertNotNull(obj);
    }
}