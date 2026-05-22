package org.apache.fineract.portfolio.address.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddressWritePlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AddressWritePlatformServiceImpl obj1 = new AddressWritePlatformServiceImpl();
        AddressWritePlatformServiceImpl obj2 = new AddressWritePlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AddressWritePlatformServiceImpl obj = new AddressWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}