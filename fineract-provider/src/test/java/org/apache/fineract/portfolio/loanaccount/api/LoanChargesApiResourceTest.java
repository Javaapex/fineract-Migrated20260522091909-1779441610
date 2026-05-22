package org.apache.fineract.portfolio.loanaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargesApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanChargesApiResource obj = new LoanChargesApiResource();
        assertNotNull(obj);
    }
}