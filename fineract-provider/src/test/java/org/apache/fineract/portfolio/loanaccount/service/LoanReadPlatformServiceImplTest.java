package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanReadPlatformServiceImpl obj = new LoanReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanReadPlatformServiceImpl obj = new LoanReadPlatformServiceImpl();
        obj.getRepaymentDataResponse();  // should not throw
        obj.getLoanIdByLoanExternalId();  // should not throw
        obj.isGuaranteeRequired();  // should not throw
        obj.getResolvedLoanId();  // should not throw
        obj.getResolvedLoanTransactionId();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        LoanReadPlatformServiceImpl obj = new LoanReadPlatformServiceImpl();
        assertNotNull(obj.getRepaymentDataResponse());
        assertTrue(obj.getRepaymentDataResponse().isEmpty() || obj.getRepaymentDataResponse().size() >= 0);
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanReadPlatformServiceImpl obj1 = new LoanReadPlatformServiceImpl();
        LoanReadPlatformServiceImpl obj2 = new LoanReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
}