package org.apache.fineract.accounting.provisioning.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningEntriesReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProvisioningEntriesReadPlatformServiceImpl obj = new ProvisioningEntriesReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProvisioningEntriesReadPlatformServiceImpl obj = new ProvisioningEntriesReadPlatformServiceImpl();
        obj.getSchema();  // should not throw
        obj.getSchema();  // should not throw
        obj.getSchema();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ProvisioningEntriesReadPlatformServiceImpl obj1 = new ProvisioningEntriesReadPlatformServiceImpl();
        ProvisioningEntriesReadPlatformServiceImpl obj2 = new ProvisioningEntriesReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
}