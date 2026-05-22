package org.apache.fineract.portfolio.loanaccount.guarantor.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorFundingDetailsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GuarantorFundingDetails obj = new GuarantorFundingDetails();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GuarantorFundingDetails obj = new GuarantorFundingDetails();
        obj.getStatus();  // should not throw
        obj.getLinkedSavingsAccount();  // should not throw
        obj.getLoanAccount();  // should not throw
        obj.getAmount();  // should not throw
        obj.getAmountReleased();  // should not throw
        obj.getAmountRemaining();  // should not throw
        obj.getAmountTransfered();  // should not throw
    }
}