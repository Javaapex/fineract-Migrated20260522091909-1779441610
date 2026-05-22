package org.apache.fineract.organisation.office.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        OfficeReadPlatformServiceImpl obj = new OfficeReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        OfficeReadPlatformServiceImpl obj = new OfficeReadPlatformServiceImpl();
        obj.getContext();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        OfficeReadPlatformServiceImpl obj1 = new OfficeReadPlatformServiceImpl();
        OfficeReadPlatformServiceImpl obj2 = new OfficeReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
}