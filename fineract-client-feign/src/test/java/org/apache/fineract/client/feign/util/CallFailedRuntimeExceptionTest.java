package org.apache.fineract.client.feign.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CallFailedRuntimeExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CallFailedRuntimeException obj = new CallFailedRuntimeException(null);
        assertNotNull(obj);
    }
}