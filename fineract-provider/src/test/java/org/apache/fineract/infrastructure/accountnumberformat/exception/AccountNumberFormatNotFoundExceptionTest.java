package org.apache.fineract.infrastructure.accountnumberformat.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountNumberFormatNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountNumberFormatNotFoundException obj = new AccountNumberFormatNotFoundException(null);
        assertNotNull(obj);
    }
}