package org.apache.fineract.portfolio.account.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateStandingInstructionCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateStandingInstructionCommandHandler obj = new UpdateStandingInstructionCommandHandler(null);
        assertNotNull(obj);
    }
}