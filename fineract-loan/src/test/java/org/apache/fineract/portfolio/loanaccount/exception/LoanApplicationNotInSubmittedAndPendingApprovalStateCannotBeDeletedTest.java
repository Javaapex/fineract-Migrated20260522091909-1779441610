package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanApplicationNotInSubmittedAndPendingApprovalStateCannotBeDeletedTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanApplicationNotInSubmittedAndPendingApprovalStateCannotBeDeleted obj = new LoanApplicationNotInSubmittedAndPendingApprovalStateCannotBeDeleted(null);
        assertNotNull(obj);
    }
}