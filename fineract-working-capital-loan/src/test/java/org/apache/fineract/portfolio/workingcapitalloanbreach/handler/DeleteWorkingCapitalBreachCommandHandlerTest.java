package org.apache.fineract.portfolio.workingcapitalloanbreach.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteWorkingCapitalBreachCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DeleteWorkingCapitalBreachCommandHandler obj = new DeleteWorkingCapitalBreachCommandHandler();
        assertNotNull(obj);
    }
}