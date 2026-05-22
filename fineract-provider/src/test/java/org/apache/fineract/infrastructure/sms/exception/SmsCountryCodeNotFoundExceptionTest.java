package org.apache.fineract.infrastructure.sms.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCountryCodeNotFoundExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCountryCodeNotFoundException obj = new SmsCountryCodeNotFoundException();
        assertNotNull(obj);
    }
}