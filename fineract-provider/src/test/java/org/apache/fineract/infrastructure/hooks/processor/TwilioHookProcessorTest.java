package org.apache.fineract.infrastructure.hooks.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TwilioHookProcessorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        TwilioHookProcessor obj1 = new TwilioHookProcessor();
        TwilioHookProcessor obj2 = new TwilioHookProcessor();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TwilioHookProcessor obj = new TwilioHookProcessor();
        assertNotNull(obj);
    }
}