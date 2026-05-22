package org.apache.fineract.portfolio.interestpauses.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateInterestPauseCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateInterestPauseCommandHandler obj = new UpdateInterestPauseCommandHandler();
        assertNotNull(obj);
    }
}