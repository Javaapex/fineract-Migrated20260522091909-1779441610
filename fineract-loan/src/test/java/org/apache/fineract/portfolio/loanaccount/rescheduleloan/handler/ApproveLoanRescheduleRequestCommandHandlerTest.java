package org.apache.fineract.portfolio.loanaccount.rescheduleloan.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApproveLoanRescheduleRequestCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ApproveLoanRescheduleRequestCommandHandler obj = new ApproveLoanRescheduleRequestCommandHandler();
        assertNotNull(obj);
    }
}