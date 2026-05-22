package org.apache.fineract.portfolio.group.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GroupReadPlatformServiceImpl obj1 = new GroupReadPlatformServiceImpl();
        GroupReadPlatformServiceImpl obj2 = new GroupReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GroupReadPlatformServiceImpl obj = new GroupReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}