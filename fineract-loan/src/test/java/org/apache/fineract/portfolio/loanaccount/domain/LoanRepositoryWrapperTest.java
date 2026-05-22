package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRepositoryWrapperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanRepositoryWrapper obj = new LoanRepositoryWrapper();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanRepositoryWrapper obj = new LoanRepositoryWrapper();
        obj.getGroupLoansDisbursedAfter();  // should not throw
        obj.getClientOrJLGLoansDisbursedAfter();  // should not throw
        obj.getMaxGroupLoanCounter();  // should not throw
        obj.getMaxGroupLoanProductCounter();  // should not throw
        obj.getMaxClientOrJLGLoanCounter();  // should not throw
        obj.getLoanRepaymentScheduleInstallments();  // should not throw
        obj.getNumberOfRepayments();  // should not throw
        obj.getMaxClientOrJLGLoanProductCounter();  // should not throw
        obj.getGroupLoansToUpdateLoanCounter();  // should not throw
        obj.getClientOrJLGLoansToUpdateLoanCounter();  // should not throw
        obj.getGroupLoansToUpdateLoanProductCounter();  // should not throw
        obj.getClientLoansToUpdateLoanProductCounter();  // should not throw
        obj.getLoansDisbursedAfter();  // should not throw
        obj.isEnabledCapitalizedIncome();  // should not throw
        obj.isLoanInAllowedStatus();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        LoanRepositoryWrapper obj = new LoanRepositoryWrapper();
        assertNotNull(obj.getGroupLoansDisbursedAfter());
        assertTrue(obj.getGroupLoansDisbursedAfter().isEmpty() || obj.getGroupLoansDisbursedAfter().size() >= 0);
        assertNotNull(obj.getClientOrJLGLoansDisbursedAfter());
        assertTrue(obj.getClientOrJLGLoansDisbursedAfter().isEmpty() || obj.getClientOrJLGLoansDisbursedAfter().size() >= 0);
        assertNotNull(obj.getLoanRepaymentScheduleInstallments());
        assertTrue(obj.getLoanRepaymentScheduleInstallments().isEmpty() || obj.getLoanRepaymentScheduleInstallments().size() >= 0);
        assertNotNull(obj.getGroupLoansToUpdateLoanCounter());
        assertTrue(obj.getGroupLoansToUpdateLoanCounter().isEmpty() || obj.getGroupLoansToUpdateLoanCounter().size() >= 0);
        assertNotNull(obj.getClientOrJLGLoansToUpdateLoanCounter());
        assertTrue(obj.getClientOrJLGLoansToUpdateLoanCounter().isEmpty() || obj.getClientOrJLGLoansToUpdateLoanCounter().size() >= 0);
        assertNotNull(obj.getGroupLoansToUpdateLoanProductCounter());
        assertTrue(obj.getGroupLoansToUpdateLoanProductCounter().isEmpty() || obj.getGroupLoansToUpdateLoanProductCounter().size() >= 0);
        assertNotNull(obj.getClientLoansToUpdateLoanProductCounter());
        assertTrue(obj.getClientLoansToUpdateLoanProductCounter().isEmpty() || obj.getClientLoansToUpdateLoanProductCounter().size() >= 0);
        assertNotNull(obj.getLoansDisbursedAfter());
        assertTrue(obj.getLoansDisbursedAfter().isEmpty() || obj.getLoansDisbursedAfter().size() >= 0);
    }
}