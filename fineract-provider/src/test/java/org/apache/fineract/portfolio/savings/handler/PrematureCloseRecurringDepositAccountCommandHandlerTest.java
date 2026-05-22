package org.apache.fineract.portfolio.savings.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PrematureCloseRecurringDepositAccountCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PrematureCloseRecurringDepositAccountCommandHandler obj = new PrematureCloseRecurringDepositAccountCommandHandler(null);
        assertNotNull(obj);
    }
}