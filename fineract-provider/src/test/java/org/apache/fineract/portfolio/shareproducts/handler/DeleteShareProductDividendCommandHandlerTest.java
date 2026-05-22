package org.apache.fineract.portfolio.shareproducts.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteShareProductDividendCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteShareProductDividendCommandHandler obj = new DeleteShareProductDividendCommandHandler(null);
        assertNotNull(obj);
    }
}