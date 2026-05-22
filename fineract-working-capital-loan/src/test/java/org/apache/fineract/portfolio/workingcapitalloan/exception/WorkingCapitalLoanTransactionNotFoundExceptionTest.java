package org.apache.fineract.portfolio.workingcapitalloan.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanTransactionNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanTransactionNotFoundException obj = new WorkingCapitalLoanTransactionNotFoundException(null, null);
        assertNotNull(obj);
    }
}