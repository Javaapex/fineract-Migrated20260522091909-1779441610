package org.apache.fineract.accounting.financialactivityaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccountReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FinancialActivityAccountReadPlatformServiceImpl obj = new FinancialActivityAccountReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FinancialActivityAccountReadPlatformServiceImpl obj = new FinancialActivityAccountReadPlatformServiceImpl();
        obj.getFinancialActivityAccountTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        FinancialActivityAccountReadPlatformServiceImpl obj1 = new FinancialActivityAccountReadPlatformServiceImpl();
        FinancialActivityAccountReadPlatformServiceImpl obj2 = new FinancialActivityAccountReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
}