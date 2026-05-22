package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientPersonConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ClientPersonConstants.class);
        assertNotNull(ClientPersonConstants.FIRST_NAME_COL);
        assertNotNull(ClientPersonConstants.LAST_NAME_COL);
        assertNotNull(ClientPersonConstants.MIDDLE_NAME_COL);
        assertNotNull(ClientPersonConstants.OFFICE_NAME_COL);
        assertNotNull(ClientPersonConstants.STAFF_NAME_COL);
        assertNotNull(ClientPersonConstants.EXTERNAL_ID_COL);
        assertNotNull(ClientPersonConstants.ACTIVE_COL);
        assertNotNull(ClientPersonConstants.SUBMITTED_ON_COL);
        assertNotNull(ClientPersonConstants.ACTIVATION_DATE_COL);
        assertNotNull(ClientPersonConstants.MOBILE_NO_COL);
        assertNotNull(ClientPersonConstants.DOB_COL);
        assertNotNull(ClientPersonConstants.CLIENT_TYPE_COL);
        assertNotNull(ClientPersonConstants.GENDER_COL);
        assertNotNull(ClientPersonConstants.CLIENT_CLASSIFICATION_COL);
        assertNotNull(ClientPersonConstants.IS_STAFF_COL);
        assertNotNull(ClientPersonConstants.ADDRESS_ENABLED_COL);
        assertNotNull(ClientPersonConstants.ADDRESS_TYPE_COL);
        assertNotNull(ClientPersonConstants.STREET_COL);
        assertNotNull(ClientPersonConstants.ADDRESS_LINE_1_COL);
        assertNotNull(ClientPersonConstants.ADDRESS_LINE_2_COL);
    }
}