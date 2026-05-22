package org.apache.fineract.infrastructure.reportmailingjob;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ReportMailingJobConstants.class);
        assertNotNull(ReportMailingJobConstants.REPORT_MAILING_JOB_ENTITY_NAME);
        assertNotNull(ReportMailingJobConstants.REPORT_MAILING_JOB_RESOURCE_NAME);
        assertNotNull(ReportMailingJobConstants.REPORT_MAILING_JOB_RUN_HISTORY_RESOURCE_NAME);
        assertNotNull(ReportMailingJobConstants.LOCALE_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.DATE_FORMAT_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.NAME_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.DESCRIPTION_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.START_DATE_TIME_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.RECURRENCE_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.EMAIL_RECIPIENTS_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.EMAIL_SUBJECT_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.EMAIL_MESSAGE_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.EMAIL_ATTACHMENT_FILE_FORMAT_ID_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.STRETCHY_REPORT_ID_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.STRETCHY_REPORT_PARAM_MAP_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.IS_ACTIVE_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.ID_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.EMAIL_ATTACHMENT_FILE_FORMAT_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.PREVIOUS_RUN_DATE_TIME_PARAM_NAME);
        assertNotNull(ReportMailingJobConstants.NEXT_RUN_DATE_TIME_PARAM_NAME);
    }
}