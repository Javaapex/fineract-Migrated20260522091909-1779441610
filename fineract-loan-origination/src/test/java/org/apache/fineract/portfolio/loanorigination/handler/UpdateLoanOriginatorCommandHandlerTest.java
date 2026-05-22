package org.apache.fineract.portfolio.loanorigination.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateLoanOriginatorCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateLoanOriginatorCommandHandler obj = new UpdateLoanOriginatorCommandHandler();
        assertNotNull(obj);
    }
}