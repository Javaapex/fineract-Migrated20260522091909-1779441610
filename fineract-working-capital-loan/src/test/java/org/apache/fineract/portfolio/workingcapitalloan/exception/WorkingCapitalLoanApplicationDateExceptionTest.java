package org.apache.fineract.portfolio.workingcapitalloan.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanApplicationDateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanApplicationDateException obj = new WorkingCapitalLoanApplicationDateException(null, null, null);
        assertNotNull(obj);
    }
}