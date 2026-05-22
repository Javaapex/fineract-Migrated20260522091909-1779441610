package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(GroupConstants.class);
        assertNotNull(GroupConstants.NAME_COL);
        assertNotNull(GroupConstants.OFFICE_NAME_COL);
        assertNotNull(GroupConstants.STAFF_NAME_COL);
        assertNotNull(GroupConstants.CENTER_NAME_COL);
        assertNotNull(GroupConstants.EXTERNAL_ID_COL);
        assertNotNull(GroupConstants.ACTIVE_COL);
        assertNotNull(GroupConstants.SUBMITTED_ON_DATE_COL);
        assertNotNull(GroupConstants.ACTIVATION_DATE_COL);
        assertNotNull(GroupConstants.MEETING_START_DATE_COL);
        assertNotNull(GroupConstants.IS_REPEATING_COL);
        assertNotNull(GroupConstants.FREQUENCY_COL);
        assertNotNull(GroupConstants.INTERVAL_COL);
        assertNotNull(GroupConstants.REPEATS_ON_DAY_COL);
        assertNotNull(GroupConstants.STATUS_COL);
        assertNotNull(GroupConstants.GROUP_ID_COL);
        assertNotNull(GroupConstants.FAILURE_COL);
        assertNotNull(GroupConstants.CLIENT_NAMES_STARTING_COL);
        assertNotNull(GroupConstants.CLIENT_NAMES_ENDING_COL);
        assertNotNull(GroupConstants.LOOKUP_OFFICE_NAME_COL);
        assertNotNull(GroupConstants.LOOKUP_OFFICE_OPENING_DATE_COL);
    }
}