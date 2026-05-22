package org.apache.fineract.portfolio.collateralmanagement.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralProductCreateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralProductCreateCommandHandler obj = new CollateralProductCreateCommandHandler();
        assertNotNull(obj);
    }
}