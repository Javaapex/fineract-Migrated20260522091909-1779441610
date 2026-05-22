package org.apache.fineract.portfolio.workingcapitalloannearbreach.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateWorkingCapitalNearBreachCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateWorkingCapitalNearBreachCommandHandler obj = new CreateWorkingCapitalNearBreachCommandHandler();
        assertNotNull(obj);
    }
}