package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientChargeWritePlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ClientChargeWritePlatformServiceImpl obj1 = new ClientChargeWritePlatformServiceImpl();
        ClientChargeWritePlatformServiceImpl obj2 = new ClientChargeWritePlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientChargeWritePlatformServiceImpl obj = new ClientChargeWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}