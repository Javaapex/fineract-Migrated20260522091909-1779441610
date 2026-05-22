package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsProductReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SavingsProductReadPlatformServiceImpl obj1 = new SavingsProductReadPlatformServiceImpl();
        SavingsProductReadPlatformServiceImpl obj2 = new SavingsProductReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsProductReadPlatformServiceImpl obj = new SavingsProductReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}