package org.apache.fineract.portfolio.rate.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateRateCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateRateCommandHandler obj = new UpdateRateCommandHandler(null);
        assertNotNull(obj);
    }
}