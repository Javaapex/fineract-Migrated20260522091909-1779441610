package org.apache.fineract.infrastructure.hooks.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(HookApiConstants.class);
        assertNotNull(HookApiConstants.webTemplateName);
        assertNotNull(HookApiConstants.elasticSearchTemplateName);
        assertNotNull(HookApiConstants.httpSMSTemplateName);
        assertNotNull(HookApiConstants.smsTemplateName);
        assertNotNull(HookApiConstants.payloadURLName);
        assertNotNull(HookApiConstants.contentTypeName);
        assertNotNull(HookApiConstants.smsProviderName);
        assertNotNull(HookApiConstants.smsProviderAccountIdName);
        assertNotNull(HookApiConstants.smsProviderTokenIdName);
        assertNotNull(HookApiConstants.phoneNumberName);
        assertNotNull(HookApiConstants.apiKeyName);
        assertNotNull(HookApiConstants.SMSProviderIdParamName);
    }
}