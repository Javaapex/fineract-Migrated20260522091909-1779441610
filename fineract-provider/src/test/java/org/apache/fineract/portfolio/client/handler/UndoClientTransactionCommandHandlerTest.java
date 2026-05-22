package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UndoClientTransactionCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UndoClientTransactionCommandHandler obj = new UndoClientTransactionCommandHandler(null);
        assertNotNull(obj);
    }
}