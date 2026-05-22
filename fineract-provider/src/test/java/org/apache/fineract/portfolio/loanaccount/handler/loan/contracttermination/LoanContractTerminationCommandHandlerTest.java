package org.apache.fineract.portfolio.loanaccount.handler.loan.contracttermination;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanContractTerminationCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanContractTerminationCommandHandler obj = new LoanContractTerminationCommandHandler();
        assertNotNull(obj);
    }
}