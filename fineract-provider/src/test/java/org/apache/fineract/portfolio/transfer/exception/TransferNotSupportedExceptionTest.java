package org.apache.fineract.portfolio.transfer.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransferNotSupportedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TransferNotSupportedException obj = new TransferNotSupportedException(null, null);
        assertNotNull(obj);
    }
}