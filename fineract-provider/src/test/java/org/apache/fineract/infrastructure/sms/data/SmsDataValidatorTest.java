package org.apache.fineract.infrastructure.sms.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SmsDataValidator obj = new SmsDataValidator(null);
        assertNotNull(obj);
    }
}