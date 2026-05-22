package org.apache.fineract.portfolio.loanaccount.domain.arrears;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanArrearsDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanArrearsData obj = new LoanArrearsData();
        assertNotNull(obj);
    }
}