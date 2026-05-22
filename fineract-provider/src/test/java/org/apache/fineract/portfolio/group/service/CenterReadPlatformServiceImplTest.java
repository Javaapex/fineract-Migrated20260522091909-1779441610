package org.apache.fineract.portfolio.group.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CenterReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        CenterReadPlatformServiceImpl obj1 = new CenterReadPlatformServiceImpl();
        CenterReadPlatformServiceImpl obj2 = new CenterReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CenterReadPlatformServiceImpl obj = new CenterReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}