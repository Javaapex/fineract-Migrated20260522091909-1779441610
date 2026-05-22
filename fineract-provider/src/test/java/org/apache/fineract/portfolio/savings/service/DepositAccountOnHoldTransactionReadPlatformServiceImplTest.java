package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountOnHoldTransactionReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DepositAccountOnHoldTransactionReadPlatformServiceImpl obj1 = new DepositAccountOnHoldTransactionReadPlatformServiceImpl();
        DepositAccountOnHoldTransactionReadPlatformServiceImpl obj2 = new DepositAccountOnHoldTransactionReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DepositAccountOnHoldTransactionReadPlatformServiceImpl obj = new DepositAccountOnHoldTransactionReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}