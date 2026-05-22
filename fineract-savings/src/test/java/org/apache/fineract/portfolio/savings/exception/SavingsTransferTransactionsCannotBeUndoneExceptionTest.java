package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsTransferTransactionsCannotBeUndoneExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsTransferTransactionsCannotBeUndoneException obj = new SavingsTransferTransactionsCannotBeUndoneException(null);
        assertNotNull(obj);
    }
}