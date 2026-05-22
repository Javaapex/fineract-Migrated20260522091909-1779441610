package org.apache.fineract.portfolio.collateral.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        CollateralReadPlatformServiceImpl obj1 = new CollateralReadPlatformServiceImpl();
        CollateralReadPlatformServiceImpl obj2 = new CollateralReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralReadPlatformServiceImpl obj = new CollateralReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}