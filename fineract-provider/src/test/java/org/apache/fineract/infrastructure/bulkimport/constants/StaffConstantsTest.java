package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(StaffConstants.class);
        assertNotNull(StaffConstants.OFFICE_NAME_COL);
        assertNotNull(StaffConstants.FIRST_NAME_COL);
        assertNotNull(StaffConstants.LAST_NAME_COL);
        assertNotNull(StaffConstants.IS_LOAN_OFFICER);
        assertNotNull(StaffConstants.MOBILE_NO_COL);
        assertNotNull(StaffConstants.JOINED_ON_COL);
        assertNotNull(StaffConstants.EXTERNAL_ID_COL);
        assertNotNull(StaffConstants.IS_ACTIVE_COL);
        assertNotNull(StaffConstants.STATUS_COL);
    }
}