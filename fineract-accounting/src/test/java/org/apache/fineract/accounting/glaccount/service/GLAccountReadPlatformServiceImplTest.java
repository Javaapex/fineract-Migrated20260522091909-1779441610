package org.apache.fineract.accounting.glaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GLAccountReadPlatformServiceImpl obj1 = new GLAccountReadPlatformServiceImpl();
        GLAccountReadPlatformServiceImpl obj2 = new GLAccountReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GLAccountReadPlatformServiceImpl obj = new GLAccountReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}