package org.apache.fineract.portfolio.loanaccount.rescheduleloan.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateLoanRescheduleRequestCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateLoanRescheduleRequestCommandHandler obj = new CreateLoanRescheduleRequestCommandHandler();
        assertNotNull(obj);
    }
}