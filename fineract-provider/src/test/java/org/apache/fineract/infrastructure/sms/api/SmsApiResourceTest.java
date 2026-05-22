package org.apache.fineract.infrastructure.sms.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsApiResource obj = new SmsApiResource();
        assertNotNull(obj);
    }
}