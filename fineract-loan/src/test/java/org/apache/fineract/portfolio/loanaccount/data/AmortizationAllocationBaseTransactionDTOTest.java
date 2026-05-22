package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AmortizationAllocationBaseTransactionDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AmortizationAllocationBaseTransactionDTO obj = new AmortizationAllocationBaseTransactionDTO();
        assertNotNull(obj);
    }
}