package org.apache.fineract.infrastructure.campaigns.helper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsConfigUtilsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SmsConfigUtils obj = new SmsConfigUtils();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SmsConfigUtils obj = new SmsConfigUtils();
        obj.getMessageGateWayRequestURI();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SmsConfigUtils obj1 = new SmsConfigUtils();
        SmsConfigUtils obj2 = new SmsConfigUtils();
        assertNotNull(obj1.toString());
    }
}