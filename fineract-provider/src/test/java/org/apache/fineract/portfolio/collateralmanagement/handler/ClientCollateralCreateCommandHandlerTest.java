package org.apache.fineract.portfolio.collateralmanagement.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralCreateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientCollateralCreateCommandHandler obj = new ClientCollateralCreateCommandHandler();
        assertNotNull(obj);
    }
}