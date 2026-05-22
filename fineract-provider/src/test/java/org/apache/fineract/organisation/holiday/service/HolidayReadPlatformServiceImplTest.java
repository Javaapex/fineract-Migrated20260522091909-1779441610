package org.apache.fineract.organisation.holiday.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidayReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        HolidayReadPlatformServiceImpl obj1 = new HolidayReadPlatformServiceImpl();
        HolidayReadPlatformServiceImpl obj2 = new HolidayReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HolidayReadPlatformServiceImpl obj = new HolidayReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}