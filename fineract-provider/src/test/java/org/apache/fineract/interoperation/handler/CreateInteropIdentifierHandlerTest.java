package org.apache.fineract.interoperation.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateInteropIdentifierHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateInteropIdentifierHandler obj = new CreateInteropIdentifierHandler(null);
        assertNotNull(obj);
    }
}