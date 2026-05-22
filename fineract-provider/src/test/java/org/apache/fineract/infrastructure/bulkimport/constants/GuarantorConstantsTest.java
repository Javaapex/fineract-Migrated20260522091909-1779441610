package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(GuarantorConstants.class);
        assertNotNull(GuarantorConstants.OFFICE_NAME_COL);
        assertNotNull(GuarantorConstants.CLIENT_NAME_COL);
        assertNotNull(GuarantorConstants.LOAN_ACCOUNT_NO_COL);
        assertNotNull(GuarantorConstants.GUARANTO_TYPE_COL);
        assertNotNull(GuarantorConstants.CLIENT_RELATIONSHIP_TYPE_COL);
        assertNotNull(GuarantorConstants.ENTITY_OFFICE_NAME_COL);
        assertNotNull(GuarantorConstants.ENTITY_ID_COL);
        assertNotNull(GuarantorConstants.FIRST_NAME_COL);
        assertNotNull(GuarantorConstants.LAST_NAME_COL);
        assertNotNull(GuarantorConstants.ADDRESS_LINE_1_COL);
        assertNotNull(GuarantorConstants.ADDRESS_LINE_2_COL);
        assertNotNull(GuarantorConstants.CITY_COL);
        assertNotNull(GuarantorConstants.DOB_COL);
        assertNotNull(GuarantorConstants.ZIP_COL);
        assertNotNull(GuarantorConstants.SAVINGS_ID_COL);
        assertNotNull(GuarantorConstants.AMOUNT);
        assertNotNull(GuarantorConstants.STATUS_COL);
        assertNotNull(GuarantorConstants.LOOKUP_CLIENT_NAME_COL);
        assertNotNull(GuarantorConstants.LOOKUP_ACCOUNT_NO_COL);
        assertNotNull(GuarantorConstants.LOOKUP_SAVINGS_CLIENT_NAME_COL);
    }
}