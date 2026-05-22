package org.apache.fineract.portfolio.collateralmanagement.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralDeleteCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientCollateralDeleteCommand obj = new ClientCollateralDeleteCommand();
        assertNotNull(obj);
    }
}