package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UndoRejectClientCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UndoRejectClientCommandHandler obj = new UndoRejectClientCommandHandler(null);
        assertNotNull(obj);
    }
}