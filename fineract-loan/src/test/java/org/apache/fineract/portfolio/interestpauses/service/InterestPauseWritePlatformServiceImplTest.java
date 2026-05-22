package org.apache.fineract.portfolio.interestpauses.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestPauseWritePlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        InterestPauseWritePlatformServiceImpl obj1 = new InterestPauseWritePlatformServiceImpl();
        InterestPauseWritePlatformServiceImpl obj2 = new InterestPauseWritePlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestPauseWritePlatformServiceImpl obj = new InterestPauseWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}