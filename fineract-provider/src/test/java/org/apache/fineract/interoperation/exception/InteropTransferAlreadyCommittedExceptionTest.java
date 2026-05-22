package org.apache.fineract.interoperation.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransferAlreadyCommittedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropTransferAlreadyCommittedException obj = new InteropTransferAlreadyCommittedException("test", "test");
        assertNotNull(obj);
    }
}