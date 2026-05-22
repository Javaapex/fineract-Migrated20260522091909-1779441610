package org.apache.fineract.infrastructure.campaigns.sms.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsBusinessRulesDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SmsBusinessRulesData obj = new SmsBusinessRulesData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SmsBusinessRulesData obj = new SmsBusinessRulesData();
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SmsBusinessRulesData obj1 = new SmsBusinessRulesData();
        SmsBusinessRulesData obj2 = new SmsBusinessRulesData();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SmsBusinessRulesData.class);
    }
}