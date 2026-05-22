package org.apache.fineract.portfolio.shareproducts.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateShareProductCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateShareProductCommandHandler obj = new UpdateShareProductCommandHandler(null);
        assertNotNull(obj);
    }
}