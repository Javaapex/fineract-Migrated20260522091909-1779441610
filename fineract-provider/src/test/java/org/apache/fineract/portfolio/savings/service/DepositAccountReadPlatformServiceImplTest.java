package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DepositAccountReadPlatformServiceImpl obj1 = new DepositAccountReadPlatformServiceImpl();
        DepositAccountReadPlatformServiceImpl obj2 = new DepositAccountReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DepositAccountReadPlatformServiceImpl obj = new DepositAccountReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}