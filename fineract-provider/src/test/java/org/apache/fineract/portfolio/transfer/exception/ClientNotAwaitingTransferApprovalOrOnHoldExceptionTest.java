package org.apache.fineract.portfolio.transfer.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientNotAwaitingTransferApprovalOrOnHoldExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientNotAwaitingTransferApprovalOrOnHoldException obj = new ClientNotAwaitingTransferApprovalOrOnHoldException(null);
        assertNotNull(obj);
    }
}