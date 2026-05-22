package org.apache.fineract.commands.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RollbackTransactionNotApprovedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RollbackTransactionNotApprovedException obj = new RollbackTransactionNotApprovedException(1L, 1L);
        assertNotNull(obj);
        obj.getResult();
    }
}