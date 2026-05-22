package org.apache.fineract.portfolio.collateralmanagement.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralDeleteCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientCollateralDeleteCommandHandler obj = new ClientCollateralDeleteCommandHandler();
        assertNotNull(obj);
    }
}