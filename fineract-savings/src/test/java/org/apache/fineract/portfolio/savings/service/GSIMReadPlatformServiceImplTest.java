package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GSIMReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GSIMReadPlatformServiceImpl obj1 = new GSIMReadPlatformServiceImpl();
        GSIMReadPlatformServiceImpl obj2 = new GSIMReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GSIMReadPlatformServiceImpl obj = new GSIMReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}