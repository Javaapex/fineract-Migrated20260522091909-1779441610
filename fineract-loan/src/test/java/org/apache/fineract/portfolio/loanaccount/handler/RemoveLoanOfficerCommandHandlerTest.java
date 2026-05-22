package org.apache.fineract.portfolio.loanaccount.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RemoveLoanOfficerCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RemoveLoanOfficerCommandHandler obj = new RemoveLoanOfficerCommandHandler();
        assertNotNull(obj);
    }
}