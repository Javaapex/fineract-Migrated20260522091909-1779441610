package org.apache.fineract.portfolio.transfer.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProposeAndAcceptClientTransferCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProposeAndAcceptClientTransferCommandHandler obj = new ProposeAndAcceptClientTransferCommandHandler(null);
        assertNotNull(obj);
    }
}