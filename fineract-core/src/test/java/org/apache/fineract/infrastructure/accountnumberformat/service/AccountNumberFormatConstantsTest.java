package org.apache.fineract.infrastructure.accountnumberformat.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountNumberFormatConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(AccountNumberFormatConstants.class);
        assertNotNull(AccountNumberFormatConstants.ENTITY_NAME);
        assertNotNull(AccountNumberFormatConstants.localeParamName);
        assertNotNull(AccountNumberFormatConstants.dateFormatParamName);
        assertNotNull(AccountNumberFormatConstants.resourceRelativeURL);
        assertNotNull(AccountNumberFormatConstants.idParamName);
        assertNotNull(AccountNumberFormatConstants.accountTypeParamName);
        assertNotNull(AccountNumberFormatConstants.prefixTypeParamName);
        assertNotNull(AccountNumberFormatConstants.prefixCharacterParamName);
        assertNotNull(AccountNumberFormatConstants.accountTypeOptionsParamName);
        assertNotNull(AccountNumberFormatConstants.prefixTypeOptionsParamName);
        assertNotNull(AccountNumberFormatConstants.EXCEPTION_DUPLICATE_ACCOUNT_TYPE);
        assertNotNull(AccountNumberFormatConstants.EXCEPTION_ACCOUNT_NUMBER_FORMAT_NOT_FOUND);
        assertNotNull(AccountNumberFormatConstants.ACCOUNT_NUMBER_FORMAT_TABLE_NAME);
        assertNotNull(AccountNumberFormatConstants.ACCOUNT_TYPE_ENUM_COLUMN_NAME);
        assertNotNull(AccountNumberFormatConstants.PREFIX_TYPE_ENUM_COLUMN_NAME);
        assertNotNull(AccountNumberFormatConstants.ACCOUNT_TYPE_UNIQUE_CONSTRAINT_NAME);
        assertNotNull(AccountNumberFormatConstants.PREFIX_CHARACTER_COLUMN_NAME);
    }
}