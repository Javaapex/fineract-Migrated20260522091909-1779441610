package org.apache.fineract.portfolio.interestpauses.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateInterestPauseCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateInterestPauseCommandHandler obj = new CreateInterestPauseCommandHandler();
        assertNotNull(obj);
    }
}