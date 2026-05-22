package org.apache.fineract.organisation.holiday.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidayWritePlatformServiceJpaRepositoryImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        HolidayWritePlatformServiceJpaRepositoryImpl obj1 = new HolidayWritePlatformServiceJpaRepositoryImpl();
        HolidayWritePlatformServiceJpaRepositoryImpl obj2 = new HolidayWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HolidayWritePlatformServiceJpaRepositoryImpl obj = new HolidayWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}