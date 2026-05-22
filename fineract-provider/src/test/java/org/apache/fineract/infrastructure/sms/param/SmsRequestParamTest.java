package org.apache.fineract.infrastructure.sms.param;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsRequestParamTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsRequestParam obj = new SmsRequestParam();
        assertNotNull(obj);
    }
}