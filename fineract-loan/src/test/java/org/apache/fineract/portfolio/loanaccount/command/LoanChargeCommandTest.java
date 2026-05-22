package org.apache.fineract.portfolio.loanaccount.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanChargeCommand obj = new LoanChargeCommand();
        assertNotNull(obj);
    }
}