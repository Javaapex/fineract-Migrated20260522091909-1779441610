package org.apache.fineract.infrastructure.campaigns.sms.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsRuntimeExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SmsRuntimeException obj = new SmsRuntimeException("test", "test");
        assertNotNull(obj);
    }
}