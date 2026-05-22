package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChartOfAccountsConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ChartOfAccountsConstants.class);
        assertNotNull(ChartOfAccountsConstants.ACCOUNT_TYPE_COL);
        assertNotNull(ChartOfAccountsConstants.ACCOUNT_NAME_COL);
        assertNotNull(ChartOfAccountsConstants.ACCOUNT_USAGE_COL);
        assertNotNull(ChartOfAccountsConstants.MANUAL_ENTRIES_ALLOWED_COL);
        assertNotNull(ChartOfAccountsConstants.PARENT_COL);
        assertNotNull(ChartOfAccountsConstants.PARENT_ID_COL);
        assertNotNull(ChartOfAccountsConstants.GL_CODE_COL);
        assertNotNull(ChartOfAccountsConstants.TAG_COL);
        assertNotNull(ChartOfAccountsConstants.TAG_ID_COL);
        assertNotNull(ChartOfAccountsConstants.DESCRIPTION_COL);
        assertNotNull(ChartOfAccountsConstants.OFFICE_COL);
        assertNotNull(ChartOfAccountsConstants.OFFICE_COL_ID);
        assertNotNull(ChartOfAccountsConstants.CURRENCY_CODE);
        assertNotNull(ChartOfAccountsConstants.DEBIT_AMOUNT);
        assertNotNull(ChartOfAccountsConstants.CREDIT_AMOUNT);
        assertNotNull(ChartOfAccountsConstants.LOOKUP_ACCOUNT_TYPE_COL);
        assertNotNull(ChartOfAccountsConstants.LOOKUP_ACCOUNT_NAME_COL);
        assertNotNull(ChartOfAccountsConstants.LOOKUP_ACCOUNT_ID_COL);
        assertNotNull(ChartOfAccountsConstants.LOOKUP_TAG_COL);
        assertNotNull(ChartOfAccountsConstants.LOOKUP_TAG_ID_COL);
    }
}