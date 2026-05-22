package org.apache.fineract.infrastructure.campaigns.email;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScheduledEmailConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ScheduledEmailConstants.class);
        assertNotNull(ScheduledEmailConstants.SCHEDULED_EMAIL_ENTITY_NAME);
        assertNotNull(ScheduledEmailConstants.LOCALE_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.DATE_FORMAT_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.NAME_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.DESCRIPTION_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.START_DATE_TIME_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.RECURRENCE_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.EMAIL_RECIPIENTS_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.EMAIL_SUBJECT_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.EMAIL_MESSAGE_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.EMAIL_ATTACHMENT_FILE_FORMAT_ID_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.STRETCHY_REPORT_ID_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.STRETCHY_REPORT_PARAM_MAP_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.IS_ACTIVE_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.ID_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.EMAIL_ATTACHMENT_FILE_FORMAT_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.PREVIOUS_RUN_DATE_TIME_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.NEXT_RUN_DATE_TIME_PARAM_NAME);
        assertNotNull(ScheduledEmailConstants.PREVIOUS_RUN_STATUS);
        assertNotNull(ScheduledEmailConstants.PREVIOUS_RUN_ERROR_LOG);
    }
}