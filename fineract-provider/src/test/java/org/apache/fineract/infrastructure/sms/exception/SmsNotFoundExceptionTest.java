package org.apache.fineract.infrastructure.sms.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SmsNotFoundException obj = new SmsNotFoundException(null);
        assertNotNull(obj);
    }
}