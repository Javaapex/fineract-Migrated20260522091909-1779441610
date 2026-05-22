package org.apache.fineract.portfolio.loanaccount.handler.loan.reaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAgingCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanReAgingCommandHandler obj = new LoanReAgingCommandHandler();
        assertNotNull(obj);
    }
}