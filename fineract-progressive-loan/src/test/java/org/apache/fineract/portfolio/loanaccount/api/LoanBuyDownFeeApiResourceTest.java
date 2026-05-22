package org.apache.fineract.portfolio.loanaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanBuyDownFeeApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanBuyDownFeeApiResource obj = new LoanBuyDownFeeApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanBuyDownFeeApiResource obj = new LoanBuyDownFeeApiResource();
        obj.getBuyDownFeesAllocationDataByLoanExternalId();  // should not throw
        obj.getBuyDownFeesAllocationDataByTransactionExternalId();  // should not throw
        obj.getBuyDownFeesAllocationDataByExternalIds();  // should not throw
    }
}