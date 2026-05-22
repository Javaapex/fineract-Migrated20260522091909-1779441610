package org.apache.fineract.interoperation.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransferAlreadyOnHoldExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropTransferAlreadyOnHoldException obj = new InteropTransferAlreadyOnHoldException("test", "test");
        assertNotNull(obj);
    }
}