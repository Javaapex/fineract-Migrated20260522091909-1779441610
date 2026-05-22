package org.apache.fineract.portfolio.collateralmanagement.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralUpdateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientCollateralUpdateCommandHandler obj = new ClientCollateralUpdateCommandHandler();
        assertNotNull(obj);
    }
}