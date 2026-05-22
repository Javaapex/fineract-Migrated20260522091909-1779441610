package org.apache.fineract.portfolio.loanorigination.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteLoanOriginatorCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DeleteLoanOriginatorCommandHandler obj = new DeleteLoanOriginatorCommandHandler();
        assertNotNull(obj);
    }
}