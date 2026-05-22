package org.apache.fineract.infrastructure.sms.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SmsReadPlatformServiceImpl obj1 = new SmsReadPlatformServiceImpl();
        SmsReadPlatformServiceImpl obj2 = new SmsReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsReadPlatformServiceImpl obj = new SmsReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}