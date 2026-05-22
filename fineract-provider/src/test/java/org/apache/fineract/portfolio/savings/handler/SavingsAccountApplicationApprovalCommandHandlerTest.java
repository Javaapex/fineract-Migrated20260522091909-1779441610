package org.apache.fineract.portfolio.savings.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountApplicationApprovalCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountApplicationApprovalCommandHandler obj = new SavingsAccountApplicationApprovalCommandHandler(null);
        assertNotNull(obj);
    }
}