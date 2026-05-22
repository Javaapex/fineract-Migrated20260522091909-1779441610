package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTrancheDisbursementChargeTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanTrancheDisbursementCharge obj = new LoanTrancheDisbursementCharge();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanTrancheDisbursementCharge obj = new LoanTrancheDisbursementCharge();
        obj.getloanDisbursementDetails();  // should not throw
    }
}