package org.apache.fineract.portfolio.savings.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UndoTransactionRecurringDepositAccountCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UndoTransactionRecurringDepositAccountCommandHandler obj = new UndoTransactionRecurringDepositAccountCommandHandler(null);
        assertNotNull(obj);
    }
}