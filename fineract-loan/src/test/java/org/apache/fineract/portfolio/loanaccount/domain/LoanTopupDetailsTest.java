package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTopupDetailsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanTopupDetails obj = new LoanTopupDetails();
        assertNotNull(obj);
        obj.setTopupAmount(java.math.BigDecimal.ONE);
        assertEquals(java.math.BigDecimal.ONE, obj.getTopupAmount());
        obj.setAccountTransferDetails(1L);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanTopupDetails obj = new LoanTopupDetails();
        obj.getLoanIdToClose();  // should not throw
    }
}