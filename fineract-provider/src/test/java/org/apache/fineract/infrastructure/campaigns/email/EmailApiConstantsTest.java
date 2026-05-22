package org.apache.fineract.infrastructure.campaigns.email;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(EmailApiConstants.class);
        assertNotNull(EmailApiConstants.RESOURCE_NAME);
        assertNotNull(EmailApiConstants.localeParamName);
        assertNotNull(EmailApiConstants.dateFormatParamName);
        assertNotNull(EmailApiConstants.idParamName);
        assertNotNull(EmailApiConstants.groupIdParamName);
        assertNotNull(EmailApiConstants.clientIdParamName);
        assertNotNull(EmailApiConstants.staffIdParamName);
        assertNotNull(EmailApiConstants.subjectParamName);
        assertNotNull(EmailApiConstants.messageParamName);
        assertNotNull(EmailApiConstants.statusParamName);
        assertNotNull(EmailApiConstants.CREATE_REQUEST_DATA_PARAMETERS);
        assertNotNull(EmailApiConstants.UPDATE_REQUEST_DATA_PARAMETERS);
        assertNotNull(EmailApiConstants.SMTP_SERVER);
        assertNotNull(EmailApiConstants.SMTP_PORT);
        assertNotNull(EmailApiConstants.SMTP_USERNAME);
        assertNotNull(EmailApiConstants.SMTP_PASSWORD);
    }
}