package org.apache.fineract.portfolio.shareaccounts.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CloseShareAccountCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CloseShareAccountCommandHandler obj = new CloseShareAccountCommandHandler(null);
        assertNotNull(obj);
    }
}