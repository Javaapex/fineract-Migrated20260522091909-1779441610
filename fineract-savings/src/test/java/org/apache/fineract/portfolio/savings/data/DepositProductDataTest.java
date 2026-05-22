package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositProductDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DepositProductData obj = new DepositProductData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new java.util.ArrayList<>(), null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.hasAccountingEnabled();
        obj.getName();
        obj.getLockinPeriodFrequencyType();
        obj.getLockinPeriodFrequency();
        obj.getId();
        obj.getNominalAnnualInterestRate();
        obj.getInterestPostingPeriodType();
        obj.getInterestCalculationType();
        obj.getInterestCalculationDaysInYearType();
        obj.getMinBalanceForInterestCalculation();
    }
}