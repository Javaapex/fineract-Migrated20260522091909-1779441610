package org.apache.fineract.portfolio.collateral.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateCollateralCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateCollateralCommandHandler obj = new CreateCollateralCommandHandler(null);
        assertNotNull(obj);
    }
}