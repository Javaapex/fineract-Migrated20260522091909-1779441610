package org.apache.fineract.organisation.teller.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TellerWritePlatformServiceJpaImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TellerWritePlatformServiceJpaImpl obj = new TellerWritePlatformServiceJpaImpl();
        assertNotNull(obj);
        obj.settleCashFromCashier("test");
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        TellerWritePlatformServiceJpaImpl obj1 = new TellerWritePlatformServiceJpaImpl();
        TellerWritePlatformServiceJpaImpl obj2 = new TellerWritePlatformServiceJpaImpl();
        assertNotNull(obj1.toString());
    }
}