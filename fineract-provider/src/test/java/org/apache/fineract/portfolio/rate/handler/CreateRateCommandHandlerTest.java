package org.apache.fineract.portfolio.rate.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateRateCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateRateCommandHandler obj = new CreateRateCommandHandler(null);
        assertNotNull(obj);
    }
}