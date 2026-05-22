package org.apache.fineract.portfolio.loanaccount.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanUpdateCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanUpdateCommand obj = new LoanUpdateCommand(null);
        assertNotNull(obj);
    }
}