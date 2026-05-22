package org.apache.fineract.infrastructure.sms.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsMessageStatusTypeTest {

    @Test
    @DisplayName("Test SmsMessageStatusType enum values")
    void testValues() throws Exception {
        SmsMessageStatusType[] vals = SmsMessageStatusType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SmsMessageStatusType v : vals) {
            assertEquals(v, SmsMessageStatusType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SmsMessageStatusType v : SmsMessageStatusType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (SmsMessageStatusType v : SmsMessageStatusType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (SmsMessageStatusType v : SmsMessageStatusType.values()) {
            assertNotNull(v.getCode());
        }
    }
}