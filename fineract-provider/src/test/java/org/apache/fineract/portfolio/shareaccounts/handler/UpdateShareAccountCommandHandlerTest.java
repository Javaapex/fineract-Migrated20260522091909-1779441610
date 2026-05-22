package org.apache.fineract.portfolio.shareaccounts.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateShareAccountCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateShareAccountCommandHandler obj = new UpdateShareAccountCommandHandler(null);
        assertNotNull(obj);
    }
}