package org.apache.fineract.portfolio.workingcapitalloannearbreach.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteWorkingCapitalNearBreachCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DeleteWorkingCapitalNearBreachCommandHandler obj = new DeleteWorkingCapitalNearBreachCommandHandler();
        assertNotNull(obj);
    }
}