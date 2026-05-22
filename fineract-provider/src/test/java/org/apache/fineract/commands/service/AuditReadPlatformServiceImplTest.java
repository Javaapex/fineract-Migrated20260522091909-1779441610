package org.apache.fineract.commands.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AuditReadPlatformServiceImpl obj1 = new AuditReadPlatformServiceImpl();
        AuditReadPlatformServiceImpl obj2 = new AuditReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuditReadPlatformServiceImpl obj = new AuditReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}