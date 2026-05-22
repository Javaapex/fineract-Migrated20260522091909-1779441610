package org.apache.fineract.portfolio.loanaccount.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRepaymentAdjustmentCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanRepaymentAdjustmentCommandHandler obj = new LoanRepaymentAdjustmentCommandHandler();
        assertNotNull(obj);
    }
}