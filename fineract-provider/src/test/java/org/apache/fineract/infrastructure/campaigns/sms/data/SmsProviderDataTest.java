package org.apache.fineract.infrastructure.campaigns.sms.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsProviderDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsProviderData obj = new SmsProviderData();
        assertNotNull(obj);
    }
}