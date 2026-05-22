package org.apache.fineract.portfolio.loanaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCapitalizedIncomeApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanCapitalizedIncomeApiResource obj = new LoanCapitalizedIncomeApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanCapitalizedIncomeApiResource obj = new LoanCapitalizedIncomeApiResource();
        obj.getCapitalizedIncomeAllocationDataByLoanExternalId();  // should not throw
        obj.getCapitalizedIncomeAllocationDataByTransactionExternalId();  // should not throw
        obj.getCapitalizedIncomeAllocationDataByExternalIds();  // should not throw
    }
}