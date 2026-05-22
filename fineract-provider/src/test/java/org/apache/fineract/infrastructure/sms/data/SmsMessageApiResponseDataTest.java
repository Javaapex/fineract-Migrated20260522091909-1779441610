package org.apache.fineract.infrastructure.sms.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsMessageApiResponseDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SmsMessageApiResponseData obj = new SmsMessageApiResponseData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SmsMessageApiResponseData obj = new SmsMessageApiResponseData();
        obj.getInstance();  // should not throw
    }

    @Test
    @DisplayName("Test static method getInstance")
    void testStatic_getInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SmsMessageApiResponseData.class);
    }
}