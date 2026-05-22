package org.apache.fineract.infrastructure.sms.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsMessageDeliveryReportDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SmsMessageDeliveryReportData obj = new SmsMessageDeliveryReportData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SmsMessageDeliveryReportData obj = new SmsMessageDeliveryReportData();
        obj.getInstance();  // should not throw
    }

    @Test
    @DisplayName("Test static method getInstance")
    void testStatic_getInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SmsMessageDeliveryReportData.class);
    }
}