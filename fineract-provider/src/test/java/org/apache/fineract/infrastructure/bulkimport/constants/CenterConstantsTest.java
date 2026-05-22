package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CenterConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(CenterConstants.class);
        assertNotNull(CenterConstants.CENTER_NAME_COL);
        assertNotNull(CenterConstants.OFFICE_NAME_COL);
        assertNotNull(CenterConstants.STAFF_NAME_COL);
        assertNotNull(CenterConstants.EXTERNAL_ID_COL);
        assertNotNull(CenterConstants.ACTIVE_COL);
        assertNotNull(CenterConstants.ACTIVATION_DATE_COL);
        assertNotNull(CenterConstants.SUBMITTED_ON_DATE_COL);
        assertNotNull(CenterConstants.MEETING_START_DATE_COL);
        assertNotNull(CenterConstants.IS_REPEATING_COL);
        assertNotNull(CenterConstants.FREQUENCY_COL);
        assertNotNull(CenterConstants.INTERVAL_COL);
        assertNotNull(CenterConstants.REPEATS_ON_DAY_COL);
        assertNotNull(CenterConstants.STATUS_COL);
        assertNotNull(CenterConstants.CENTER_ID_COL);
        assertNotNull(CenterConstants.FAILURE_COL);
        assertNotNull(CenterConstants.GROUP_NAMES_STARTING_COL);
        assertNotNull(CenterConstants.GROUP_NAMES_ENDING_COL);
        assertNotNull(CenterConstants.LOOKUP_OFFICE_NAME_COL);
        assertNotNull(CenterConstants.LOOKUP_OFFICE_OPENING_DATE_COL);
        assertNotNull(CenterConstants.LOOKUP_REPEAT_NORMAL_COL);
    }
}