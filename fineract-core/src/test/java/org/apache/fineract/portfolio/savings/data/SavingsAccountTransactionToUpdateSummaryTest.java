package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionToUpdateSummaryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountTransactionToUpdateSummary obj = new SavingsAccountTransactionToUpdateSummary();
        assertNotNull(obj);
    }
}