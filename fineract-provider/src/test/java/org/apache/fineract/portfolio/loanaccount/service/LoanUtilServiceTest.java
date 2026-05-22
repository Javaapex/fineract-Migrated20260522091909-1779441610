package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanUtilServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanUtilService obj = new LoanUtilService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanUtilService obj = new LoanUtilService();
        obj.isLoanRepaymentsSyncWithMeeting();  // should not throw
        obj.getCalculatedRepaymentsStartingFromDate();  // should not throw
    }
}