package org.apache.fineract.portfolio.account.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UndoAccountTransferCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UndoAccountTransferCommandHandler obj = new UndoAccountTransferCommandHandler();
        assertNotNull(obj);
    }
}