package org.apache.fineract.portfolio.collateral.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteCollateralCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteCollateralCommandHandler obj = new DeleteCollateralCommandHandler(null);
        assertNotNull(obj);
    }
}