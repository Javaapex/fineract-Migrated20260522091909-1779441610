package org.apache.fineract.portfolio.loanaccount.handler.loan.reamortization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanUndoReAmortizationCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanUndoReAmortizationCommandHandler obj = new LoanUndoReAmortizationCommandHandler();
        assertNotNull(obj);
    }
}