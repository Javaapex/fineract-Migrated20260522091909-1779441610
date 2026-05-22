package org.apache.fineract.portfolio.shareproducts.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApproveShareProductDividendCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ApproveShareProductDividendCommandHandler obj = new ApproveShareProductDividendCommandHandler(null);
        assertNotNull(obj);
    }
}