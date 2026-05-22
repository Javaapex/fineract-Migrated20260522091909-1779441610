package org.apache.fineract.portfolio.interestratechart;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartSlabApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(InterestRateChartSlabApiConstants.class);
        assertNotNull(InterestRateChartSlabApiConstants.INTERESTRATE_CHART_SLAB_RESOURCE_NAME);
        assertNotNull(InterestRateChartSlabApiConstants.localeParamName);
        assertNotNull(InterestRateChartSlabApiConstants.dateFormatParamName);
        assertNotNull(InterestRateChartSlabApiConstants.idParamName);
        assertNotNull(InterestRateChartSlabApiConstants.descriptionParamName);
        assertNotNull(InterestRateChartSlabApiConstants.periodTypeParamName);
        assertNotNull(InterestRateChartSlabApiConstants.fromPeriodParamName);
        assertNotNull(InterestRateChartSlabApiConstants.toPeriodParamName);
        assertNotNull(InterestRateChartSlabApiConstants.amountRangeFromParamName);
        assertNotNull(InterestRateChartSlabApiConstants.amountRangeToParamName);
        assertNotNull(InterestRateChartSlabApiConstants.annualInterestRateParamName);
        assertNotNull(InterestRateChartSlabApiConstants.currencyCodeParamName);
        assertNotNull(InterestRateChartSlabApiConstants.incentivesParamName);
    }
}