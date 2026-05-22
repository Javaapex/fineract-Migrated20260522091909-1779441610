package org.apache.fineract.interoperation.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PrepareInteropTransferHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PrepareInteropTransferHandler obj = new PrepareInteropTransferHandler(null);
        assertNotNull(obj);
    }
}