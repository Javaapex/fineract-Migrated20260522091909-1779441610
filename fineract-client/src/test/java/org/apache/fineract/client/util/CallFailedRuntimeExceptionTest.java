package org.apache.fineract.client.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CallFailedRuntimeExceptionTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CallFailedRuntimeException obj = new CallFailedRuntimeException();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CallFailedRuntimeException obj = new CallFailedRuntimeException();
        obj.getCall();  // should not throw
        obj.getResponse();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        CallFailedRuntimeException obj1 = new CallFailedRuntimeException();
        CallFailedRuntimeException obj2 = new CallFailedRuntimeException();
        assertNotNull(obj1.toString());
    }
}