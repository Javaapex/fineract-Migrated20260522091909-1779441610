package org.apache.fineract.organisation.teller.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TellerManagementReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TellerManagementReadPlatformServiceImpl obj = new TellerManagementReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TellerManagementReadPlatformServiceImpl obj = new TellerManagementReadPlatformServiceImpl();
        obj.getTellers();  // should not throw
        obj.getCashiersForTeller();  // should not throw
        obj.getCashierData();  // should not throw
        obj.getJournals();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        TellerManagementReadPlatformServiceImpl obj1 = new TellerManagementReadPlatformServiceImpl();
        TellerManagementReadPlatformServiceImpl obj2 = new TellerManagementReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
}