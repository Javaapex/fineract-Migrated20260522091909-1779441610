package org.apache.fineract.interoperation.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransferMissingExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropTransferMissingException obj = new InteropTransferMissingException("test", "test");
        assertNotNull(obj);
    }
}