package org.apache.fineract.portfolio.fund.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateFundCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateFundCommandHandler obj = new CreateFundCommandHandler(null);
        assertNotNull(obj);
    }
}