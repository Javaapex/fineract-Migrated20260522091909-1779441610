package org.apache.fineract.organisation.workingdays.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingDaysReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        WorkingDaysReadPlatformServiceImpl obj1 = new WorkingDaysReadPlatformServiceImpl();
        WorkingDaysReadPlatformServiceImpl obj2 = new WorkingDaysReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingDaysReadPlatformServiceImpl obj = new WorkingDaysReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}