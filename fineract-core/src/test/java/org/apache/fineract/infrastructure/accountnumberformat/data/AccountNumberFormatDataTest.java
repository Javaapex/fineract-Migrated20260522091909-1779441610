package org.apache.fineract.infrastructure.accountnumberformat.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountNumberFormatDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountNumberFormatData obj = new AccountNumberFormatData(null, null, null, null);
        assertNotNull(obj);
        obj.getId();
        obj.getAccountType();
        obj.getPrefixType();
        obj.getAccountTypeOptions();
        obj.getPrefixTypeOptions();
    }
}