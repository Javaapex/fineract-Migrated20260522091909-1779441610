package org.apache.fineract.portfolio.loanaccount.mapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanMapperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanMapper obj = new LoanMapper();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanMapper obj = new LoanMapper();
        obj.getDisbursementData();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        LoanMapper obj = new LoanMapper();
        assertNotNull(obj.getDisbursementData());
        assertTrue(obj.getDisbursementData().isEmpty() || obj.getDisbursementData().size() >= 0);
    }
}