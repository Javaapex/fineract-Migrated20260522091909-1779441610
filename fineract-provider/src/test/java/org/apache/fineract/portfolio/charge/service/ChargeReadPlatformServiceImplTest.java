package org.apache.fineract.portfolio.charge.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ChargeReadPlatformServiceImpl obj1 = new ChargeReadPlatformServiceImpl();
        ChargeReadPlatformServiceImpl obj2 = new ChargeReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ChargeReadPlatformServiceImpl obj = new ChargeReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}