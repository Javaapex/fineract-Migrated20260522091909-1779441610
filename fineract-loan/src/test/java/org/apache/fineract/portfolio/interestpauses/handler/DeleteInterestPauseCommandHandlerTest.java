package org.apache.fineract.portfolio.interestpauses.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteInterestPauseCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DeleteInterestPauseCommandHandler obj = new DeleteInterestPauseCommandHandler();
        assertNotNull(obj);
    }
}