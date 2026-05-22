package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(OfficeConstants.class);
        assertNotNull(OfficeConstants.OFFICE_NAME_COL);
        assertNotNull(OfficeConstants.PARENT_OFFICE_NAME_COL);
        assertNotNull(OfficeConstants.PARENT_OFFICE_ID_COL);
        assertNotNull(OfficeConstants.OPENED_ON_COL);
        assertNotNull(OfficeConstants.EXTERNAL_ID_COL);
        assertNotNull(OfficeConstants.LOOKUP_OFFICE_COL);
        assertNotNull(OfficeConstants.LOOKUP_OFFICE_ID_COL);
        assertNotNull(OfficeConstants.STATUS_COL);
    }
}