package org.apache.fineract.portfolio.loanaccount.service.contracttermination;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanContractTerminationServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanContractTerminationServiceImpl obj = new LoanContractTerminationServiceImpl();
        assertNotNull(obj);
    }
}