package org.apache.fineract.portfolio.collateral.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateCollateralCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateCollateralCommandHandler obj = new UpdateCollateralCommandHandler(null);
        assertNotNull(obj);
    }
}