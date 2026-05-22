package org.apache.fineract.infrastructure.sms.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCreationRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCreationRequest obj = new SmsCreationRequest();
        assertNotNull(obj);
    }
}