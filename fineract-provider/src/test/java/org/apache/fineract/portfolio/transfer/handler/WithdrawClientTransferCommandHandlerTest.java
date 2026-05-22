package org.apache.fineract.portfolio.transfer.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WithdrawClientTransferCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WithdrawClientTransferCommandHandler obj = new WithdrawClientTransferCommandHandler(null);
        assertNotNull(obj);
    }
}