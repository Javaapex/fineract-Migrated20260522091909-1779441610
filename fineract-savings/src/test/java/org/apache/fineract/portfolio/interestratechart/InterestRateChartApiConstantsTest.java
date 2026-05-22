package org.apache.fineract.portfolio.interestratechart;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(InterestRateChartApiConstants.class);
        assertNotNull(InterestRateChartApiConstants.INTERESTRATE_CHART_RESOURCE_NAME);
        assertNotNull(InterestRateChartApiConstants.summitalAction);
        assertNotNull(InterestRateChartApiConstants.COMMAND_UNDO_TRANSACTION);
        assertNotNull(InterestRateChartApiConstants.localeParamName);
        assertNotNull(InterestRateChartApiConstants.dateFormatParamName);
        assertNotNull(InterestRateChartApiConstants.idParamName);
        assertNotNull(InterestRateChartApiConstants.nameParamName);
        assertNotNull(InterestRateChartApiConstants.descriptionParamName);
        assertNotNull(InterestRateChartApiConstants.fromDateParamName);
        assertNotNull(InterestRateChartApiConstants.endDateParamName);
        assertNotNull(InterestRateChartApiConstants.productIdParamName);
        assertNotNull(InterestRateChartApiConstants.productNameParamName);
        assertNotNull(InterestRateChartApiConstants.isPrimaryGroupingByAmountParamName);
        assertNotNull(InterestRateChartApiConstants.periodTypeParamName);
        assertNotNull(InterestRateChartApiConstants.fromPeriodParamName);
        assertNotNull(InterestRateChartApiConstants.toPeriodParamName);
        assertNotNull(InterestRateChartApiConstants.amountRangeFromParamName);
        assertNotNull(InterestRateChartApiConstants.amountRangeToParamName);
        assertNotNull(InterestRateChartApiConstants.annualInterestRateParamName);
        assertNotNull(InterestRateChartApiConstants.interestRateForFemaleParamName);
    }
}