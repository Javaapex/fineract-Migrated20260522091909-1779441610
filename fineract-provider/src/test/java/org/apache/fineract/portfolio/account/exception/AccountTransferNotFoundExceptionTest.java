package org.apache.fineract.portfolio.account.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransferNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountTransferNotFoundException obj = new AccountTransferNotFoundException(null);
        assertNotNull(obj);
    }
}