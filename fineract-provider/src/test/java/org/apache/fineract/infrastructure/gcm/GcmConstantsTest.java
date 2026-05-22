package org.apache.fineract.infrastructure.gcm;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GcmConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(GcmConstants.class);
        assertNotNull(GcmConstants.title);
        assertNotNull(GcmConstants.defaultIcon);
        assertNotNull(GcmConstants.PARAM_TO);
        assertNotNull(GcmConstants.TOPIC_PREFIX);
        assertNotNull(GcmConstants.PARAM_REGISTRATION_ID);
        assertNotNull(GcmConstants.PARAM_COLLAPSE_KEY);
        assertNotNull(GcmConstants.PARAM_DELAY_WHILE_IDLE);
        assertNotNull(GcmConstants.PARAM_DRY_RUN);
        assertNotNull(GcmConstants.PARAM_RESTRICTED_PACKAGE_NAME);
        assertNotNull(GcmConstants.PARAM_TIME_TO_LIVE);
        assertNotNull(GcmConstants.PARAM_PRIORITY);
        assertNotNull(GcmConstants.PARAM_CONTENT_AVAILABLE);
        assertNotNull(GcmConstants.MESSAGE_PRIORITY_NORMAL);
        assertNotNull(GcmConstants.MESSAGE_PRIORITY_HIGH);
        assertNotNull(GcmConstants.ERROR_UNAVAILABLE);
        assertNotNull(GcmConstants.ERROR_INTERNAL_SERVER_ERROR);
        assertNotNull(GcmConstants.TOKEN_CANONICAL_REG_ID);
        assertNotNull(GcmConstants.JSON_REGISTRATION_IDS);
        assertNotNull(GcmConstants.JSON_TO);
        assertNotNull(GcmConstants.JSON_PAYLOAD);
    }
}