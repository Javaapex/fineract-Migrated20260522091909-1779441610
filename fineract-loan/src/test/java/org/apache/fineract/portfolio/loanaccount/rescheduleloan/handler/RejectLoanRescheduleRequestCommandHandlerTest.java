package org.apache.fineract.portfolio.loanaccount.rescheduleloan.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RejectLoanRescheduleRequestCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RejectLoanRescheduleRequestCommandHandler obj = new RejectLoanRescheduleRequestCommandHandler();
        assertNotNull(obj);
    }
}