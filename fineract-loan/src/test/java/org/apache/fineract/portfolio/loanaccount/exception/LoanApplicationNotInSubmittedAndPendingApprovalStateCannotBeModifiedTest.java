package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanApplicationNotInSubmittedAndPendingApprovalStateCannotBeModifiedTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanApplicationNotInSubmittedAndPendingApprovalStateCannotBeModified obj = new LoanApplicationNotInSubmittedAndPendingApprovalStateCannotBeModified(null);
        assertNotNull(obj);
    }
}