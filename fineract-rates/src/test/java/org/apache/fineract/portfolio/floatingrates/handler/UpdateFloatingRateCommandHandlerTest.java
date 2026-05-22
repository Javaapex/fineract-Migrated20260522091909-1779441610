package org.apache.fineract.portfolio.floatingrates.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateFloatingRateCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateFloatingRateCommandHandler obj = new UpdateFloatingRateCommandHandler(null);
        assertNotNull(obj);
    }
}