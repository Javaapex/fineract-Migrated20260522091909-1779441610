package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingBridgeLoanTransactionDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingBridgeLoanTransactionDTO obj = new AccountingBridgeLoanTransactionDTO();
        assertNotNull(obj);
    }
}