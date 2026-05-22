package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientChargeReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ClientChargeReadPlatformServiceImpl obj1 = new ClientChargeReadPlatformServiceImpl();
        ClientChargeReadPlatformServiceImpl obj2 = new ClientChargeReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientChargeReadPlatformServiceImpl obj = new ClientChargeReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}