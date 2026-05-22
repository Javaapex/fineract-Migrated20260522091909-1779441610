package org.apache.fineract.infrastructure.sms;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SmsApiConstants.class);
        assertNotNull(SmsApiConstants.RESOURCE_NAME);
        assertNotNull(SmsApiConstants.localeParamName);
        assertNotNull(SmsApiConstants.dateFormatParamName);
        assertNotNull(SmsApiConstants.idParamName);
        assertNotNull(SmsApiConstants.groupIdParamName);
        assertNotNull(SmsApiConstants.externalIdParamName);
        assertNotNull(SmsApiConstants.clientIdParamName);
        assertNotNull(SmsApiConstants.staffIdParamName);
        assertNotNull(SmsApiConstants.messageParamName);
        assertNotNull(SmsApiConstants.campaignIdParamName);
        assertNotNull(SmsApiConstants.statusParamName);
    }
}