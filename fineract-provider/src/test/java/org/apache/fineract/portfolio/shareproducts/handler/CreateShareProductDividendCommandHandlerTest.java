package org.apache.fineract.portfolio.shareproducts.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateShareProductDividendCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateShareProductDividendCommandHandler obj = new CreateShareProductDividendCommandHandler(null);
        assertNotNull(obj);
    }
}