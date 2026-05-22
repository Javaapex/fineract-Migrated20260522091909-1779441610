package org.apache.fineract.accounting.financialactivityaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccountsConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(FinancialActivityAccountsConstants.class);
        assertNotNull(FinancialActivityAccountsConstants.ID_PARAM_NAME);
        assertNotNull(FinancialActivityAccountsConstants.FINANCIAL_ACTIVITY_DATA_PARAM_NAME);
        assertNotNull(FinancialActivityAccountsConstants.GL_ACCOUNT_DATA_PARAM_NAME);
        assertNotNull(FinancialActivityAccountsConstants.GL_ACCOUNT_OPTIONS_PARAM_NAME);
        assertNotNull(FinancialActivityAccountsConstants.FINANCIAL_ACTIVITY_OPTIONS_PARAM_NAME);
        assertNotNull(FinancialActivityAccountsConstants.RESOURCE_NAME_FOR_PERMISSION);
    }
}