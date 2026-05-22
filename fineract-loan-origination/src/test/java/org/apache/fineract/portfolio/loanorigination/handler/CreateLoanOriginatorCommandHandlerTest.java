package org.apache.fineract.portfolio.loanorigination.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateLoanOriginatorCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateLoanOriginatorCommandHandler obj = new CreateLoanOriginatorCommandHandler();
        assertNotNull(obj);
    }
}