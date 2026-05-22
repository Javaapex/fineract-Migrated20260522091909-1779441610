package org.apache.fineract.interoperation.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateInteropRequestHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateInteropRequestHandler obj = new CreateInteropRequestHandler(null);
        assertNotNull(obj);
    }
}