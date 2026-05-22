package org.apache.fineract.infrastructure.accountnumberformat.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountNumberFormatDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountNumberFormatDataValidator obj = new AccountNumberFormatDataValidator(null);
        assertNotNull(obj);
    }
}