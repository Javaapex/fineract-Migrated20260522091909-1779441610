package org.apache.fineract.infrastructure.sms.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsMessageAssemblerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SmsMessageAssembler obj = new SmsMessageAssembler(null, null, null, null, null, null);
        assertNotNull(obj);
    }
}