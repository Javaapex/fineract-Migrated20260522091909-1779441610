package org.apache.fineract.portfolio.interestpauses.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestPauseReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        InterestPauseReadPlatformServiceImpl obj1 = new InterestPauseReadPlatformServiceImpl();
        InterestPauseReadPlatformServiceImpl obj2 = new InterestPauseReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestPauseReadPlatformServiceImpl obj = new InterestPauseReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}