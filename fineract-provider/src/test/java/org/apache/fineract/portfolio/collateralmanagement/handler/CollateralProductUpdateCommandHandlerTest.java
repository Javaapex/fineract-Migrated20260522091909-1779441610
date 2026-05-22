package org.apache.fineract.portfolio.collateralmanagement.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralProductUpdateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralProductUpdateCommandHandler obj = new CollateralProductUpdateCommandHandler();
        assertNotNull(obj);
    }
}