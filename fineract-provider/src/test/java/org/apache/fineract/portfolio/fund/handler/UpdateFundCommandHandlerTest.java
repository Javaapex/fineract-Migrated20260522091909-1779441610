package org.apache.fineract.portfolio.fund.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateFundCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateFundCommandHandler obj = new UpdateFundCommandHandler(null);
        assertNotNull(obj);
    }
}