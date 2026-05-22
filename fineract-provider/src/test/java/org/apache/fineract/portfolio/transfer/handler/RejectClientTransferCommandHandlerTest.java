package org.apache.fineract.portfolio.transfer.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RejectClientTransferCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RejectClientTransferCommandHandler obj = new RejectClientTransferCommandHandler(null);
        assertNotNull(obj);
    }
}