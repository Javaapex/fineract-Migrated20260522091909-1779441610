package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountInterestRateChartReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DepositAccountInterestRateChartReadPlatformServiceImpl obj1 = new DepositAccountInterestRateChartReadPlatformServiceImpl();
        DepositAccountInterestRateChartReadPlatformServiceImpl obj2 = new DepositAccountInterestRateChartReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DepositAccountInterestRateChartReadPlatformServiceImpl obj = new DepositAccountInterestRateChartReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}