package org.apache.fineract.portfolio.collateralmanagement.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientCollateralUpdateCommand obj = new ClientCollateralUpdateCommand();
        assertNotNull(obj);
    }
}