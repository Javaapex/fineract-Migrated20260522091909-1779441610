package org.apache.fineract.portfolio.workingcapitalloan.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanApplicationNotInSubmittedStateCannotBeModifiedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanApplicationNotInSubmittedStateCannotBeModifiedException obj = new WorkingCapitalLoanApplicationNotInSubmittedStateCannotBeModifiedException(null);
        assertNotNull(obj);
    }
}