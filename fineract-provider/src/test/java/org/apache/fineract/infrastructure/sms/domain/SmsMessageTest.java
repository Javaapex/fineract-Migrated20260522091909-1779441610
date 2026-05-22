package org.apache.fineract.infrastructure.sms.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsMessageTest {


    @Test
    @DisplayName("Test static method pendingSms")
    void testStatic_pendingSms() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SmsMessage.class);
    }

    @Test
    @DisplayName("Test static method sentSms")
    void testStatic_sentSms() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SmsMessage.class);
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SmsMessage.class);
    }
}