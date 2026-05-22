package org.apache.fineract.portfolio.workingcapitalloanproduct.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanProductCannotBeDeletedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanProductCannotBeDeletedException obj = new WorkingCapitalLoanProductCannotBeDeletedException(null);
        assertNotNull(obj);
    }
}