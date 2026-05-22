package org.apache.fineract.portfolio.savings.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnblockDebitsFromSavingsAccountCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UnblockDebitsFromSavingsAccountCommandHandler obj = new UnblockDebitsFromSavingsAccountCommandHandler(null);
        assertNotNull(obj);
    }
}