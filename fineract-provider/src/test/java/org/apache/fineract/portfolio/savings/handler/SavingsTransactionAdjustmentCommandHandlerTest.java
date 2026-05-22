package org.apache.fineract.portfolio.savings.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsTransactionAdjustmentCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsTransactionAdjustmentCommandHandler obj = new SavingsTransactionAdjustmentCommandHandler(null);
        assertNotNull(obj);
    }
}