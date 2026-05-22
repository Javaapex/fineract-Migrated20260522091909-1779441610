package org.apache.fineract.portfolio.loanaccount.handler.loan.reaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanUndoReAgingCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanUndoReAgingCommandHandler obj = new LoanUndoReAgingCommandHandler();
        assertNotNull(obj);
    }
}