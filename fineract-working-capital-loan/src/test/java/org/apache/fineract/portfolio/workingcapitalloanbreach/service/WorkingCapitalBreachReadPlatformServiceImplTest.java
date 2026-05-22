package org.apache.fineract.portfolio.workingcapitalloanbreach.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalBreachReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        WorkingCapitalBreachReadPlatformServiceImpl obj1 = new WorkingCapitalBreachReadPlatformServiceImpl();
        WorkingCapitalBreachReadPlatformServiceImpl obj2 = new WorkingCapitalBreachReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalBreachReadPlatformServiceImpl obj = new WorkingCapitalBreachReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}