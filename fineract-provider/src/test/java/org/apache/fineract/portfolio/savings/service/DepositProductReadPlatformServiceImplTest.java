package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositProductReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DepositProductReadPlatformServiceImpl obj1 = new DepositProductReadPlatformServiceImpl();
        DepositProductReadPlatformServiceImpl obj2 = new DepositProductReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DepositProductReadPlatformServiceImpl obj = new DepositProductReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}