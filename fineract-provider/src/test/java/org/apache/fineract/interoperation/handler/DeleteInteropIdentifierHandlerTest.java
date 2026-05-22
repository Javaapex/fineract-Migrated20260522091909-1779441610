package org.apache.fineract.interoperation.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteInteropIdentifierHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteInteropIdentifierHandler obj = new DeleteInteropIdentifierHandler(null);
        assertNotNull(obj);
    }
}