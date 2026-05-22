package org.apache.fineract.portfolio.transfer.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AcceptClientTransferCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AcceptClientTransferCommandHandler obj = new AcceptClientTransferCommandHandler(null);
        assertNotNull(obj);
    }
}