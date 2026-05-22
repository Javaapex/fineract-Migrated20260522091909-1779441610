package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientEntityConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ClientEntityConstants.class);
        assertNotNull(ClientEntityConstants.NAME_COL);
        assertNotNull(ClientEntityConstants.OFFICE_NAME_COL);
        assertNotNull(ClientEntityConstants.STAFF_NAME_COL);
        assertNotNull(ClientEntityConstants.INCOPORATION_DATE_COL);
        assertNotNull(ClientEntityConstants.INCOPORATION_VALID_TILL_COL);
        assertNotNull(ClientEntityConstants.MOBILE_NO_COL);
        assertNotNull(ClientEntityConstants.CLIENT_TYPE_COL);
        assertNotNull(ClientEntityConstants.CLIENT_CLASSIFICATION_COL);
        assertNotNull(ClientEntityConstants.INCOPORATION_NUMBER_COL);
        assertNotNull(ClientEntityConstants.MAIN_BUSINESS_LINE);
        assertNotNull(ClientEntityConstants.CONSTITUTION_COL);
        assertNotNull(ClientEntityConstants.REMARKS_COL);
        assertNotNull(ClientEntityConstants.EXTERNAL_ID_COL);
        assertNotNull(ClientEntityConstants.ACTIVE_COL);
        assertNotNull(ClientEntityConstants.SUBMITTED_ON_COL);
        assertNotNull(ClientEntityConstants.ACTIVATION_DATE_COL);
        assertNotNull(ClientEntityConstants.ADDRESS_ENABLED);
        assertNotNull(ClientEntityConstants.ADDRESS_TYPE_COL);
        assertNotNull(ClientEntityConstants.STREET_COL);
        assertNotNull(ClientEntityConstants.ADDRESS_LINE_1_COL);
    }
}