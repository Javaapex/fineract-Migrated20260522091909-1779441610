package org.apache.fineract.portfolio.shareproducts.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateShareProductCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateShareProductCommandHandler obj = new CreateShareProductCommandHandler(null);
        assertNotNull(obj);
    }
}