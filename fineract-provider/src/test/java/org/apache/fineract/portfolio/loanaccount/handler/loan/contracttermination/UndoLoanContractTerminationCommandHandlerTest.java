package org.apache.fineract.portfolio.loanaccount.handler.loan.contracttermination;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UndoLoanContractTerminationCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UndoLoanContractTerminationCommandHandler obj = new UndoLoanContractTerminationCommandHandler();
        assertNotNull(obj);
    }
}