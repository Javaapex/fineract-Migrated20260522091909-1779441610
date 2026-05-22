package org.apache.fineract.portfolio.account;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountDetailConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(AccountDetailConstants.class);
        assertNotNull(AccountDetailConstants.localeParamName);
        assertNotNull(AccountDetailConstants.dateFormatParamName);
        assertNotNull(AccountDetailConstants.idParamName);
        assertNotNull(AccountDetailConstants.fromOfficeIdParamName);
        assertNotNull(AccountDetailConstants.fromClientIdParamName);
        assertNotNull(AccountDetailConstants.fromAccountIdParamName);
        assertNotNull(AccountDetailConstants.fromAccountTypeParamName);
        assertNotNull(AccountDetailConstants.toOfficeIdParamName);
        assertNotNull(AccountDetailConstants.toClientIdParamName);
        assertNotNull(AccountDetailConstants.toAccountIdParamName);
        assertNotNull(AccountDetailConstants.toAccountTypeParamName);
        assertNotNull(AccountDetailConstants.transferTypeParamName);
    }
}