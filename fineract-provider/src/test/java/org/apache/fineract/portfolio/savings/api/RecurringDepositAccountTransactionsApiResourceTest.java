package org.apache.fineract.portfolio.savings.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositAccountTransactionsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RecurringDepositAccountTransactionsApiResource obj = new RecurringDepositAccountTransactionsApiResource();
        assertNotNull(obj);
    }
}