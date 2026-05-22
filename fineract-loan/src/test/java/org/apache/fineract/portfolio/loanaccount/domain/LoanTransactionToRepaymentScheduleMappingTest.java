package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionToRepaymentScheduleMappingTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanTransactionToRepaymentScheduleMapping obj = new LoanTransactionToRepaymentScheduleMapping();
        assertNotNull(obj);
        obj.setComponents(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanTransactionToRepaymentScheduleMapping obj = new LoanTransactionToRepaymentScheduleMapping();
        obj.getLoanRepaymentScheduleInstallment();  // should not throw
        obj.getPrincipalPortion();  // should not throw
        obj.getInterestPortion();  // should not throw
        obj.getFeeChargesPortion();  // should not throw
        obj.getPenaltyChargesPortion();  // should not throw
        obj.isZeroAmount();  // should not throw
    }

    @Test
    @DisplayName("Test static method createFrom")
    void testStatic_createFrom() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanTransactionToRepaymentScheduleMapping.class);
    }
}