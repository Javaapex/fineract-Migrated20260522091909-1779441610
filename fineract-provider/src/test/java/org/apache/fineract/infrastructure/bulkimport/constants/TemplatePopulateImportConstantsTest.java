package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplatePopulateImportConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(TemplatePopulateImportConstants.class);
        assertNotNull(TemplatePopulateImportConstants.SMALL_COL_SIZE);
        assertNotNull(TemplatePopulateImportConstants.MEDIUM_COL_SIZE);
        assertNotNull(TemplatePopulateImportConstants.LARGE_COL_SIZE);
        assertNotNull(TemplatePopulateImportConstants.EXTRALARGE_COL_SIZE);
        assertNotNull(TemplatePopulateImportConstants.OFFICE_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.CENTER_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.STAFF_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.GROUP_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.CHARGE_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.CHART_OF_ACCOUNTS_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.CLIENT_ENTITY_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.CLIENT_PERSON_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.CLIENT_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.FIXED_DEPOSIT_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.FIXED_DEPOSIT_TRANSACTION_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.PRODUCT_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.GUARANTOR_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.EXTRAS_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.GL_ACCOUNTS_SHEET_NAME);
        assertNotNull(TemplatePopulateImportConstants.SAVINGS_ACCOUNTS_SHEET_NAME);
    }
}