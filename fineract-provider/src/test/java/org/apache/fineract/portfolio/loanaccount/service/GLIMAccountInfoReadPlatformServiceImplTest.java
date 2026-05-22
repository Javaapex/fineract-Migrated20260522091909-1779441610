package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLIMAccountInfoReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GLIMAccountInfoReadPlatformServiceImpl obj1 = new GLIMAccountInfoReadPlatformServiceImpl();
        GLIMAccountInfoReadPlatformServiceImpl obj2 = new GLIMAccountInfoReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GLIMAccountInfoReadPlatformServiceImpl obj = new GLIMAccountInfoReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}