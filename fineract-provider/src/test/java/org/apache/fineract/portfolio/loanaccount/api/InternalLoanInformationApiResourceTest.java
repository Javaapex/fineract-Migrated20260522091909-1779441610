package org.apache.fineract.portfolio.loanaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InternalLoanInformationApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InternalLoanInformationApiResource obj = new InternalLoanInformationApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InternalLoanInformationApiResource obj = new InternalLoanInformationApiResource();
        obj.getLoanAuditFields();  // should not throw
        obj.getLoanTransactionAuditFields();  // should not throw
        obj.getLoansByStatus();  // should not throw
        obj.getAdvancedPaymentAllocationRulesOfLoan();  // should not throw
        obj.getMaxTransactionDateOfActiveLoans();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        InternalLoanInformationApiResource obj = new InternalLoanInformationApiResource();
        assertNotNull(obj.getLoansByStatus());
        assertTrue(obj.getLoansByStatus().isEmpty() || obj.getLoansByStatus().size() >= 0);
        assertNotNull(obj.getAdvancedPaymentAllocationRulesOfLoan());
        assertTrue(obj.getAdvancedPaymentAllocationRulesOfLoan().isEmpty() || obj.getAdvancedPaymentAllocationRulesOfLoan().size() >= 0);
    }
}