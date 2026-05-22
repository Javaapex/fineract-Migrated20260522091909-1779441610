package org.apache.fineract.portfolio.collateralmanagement.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralProductCreateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralProductCreateCommand obj = new CollateralProductCreateCommand();
        assertNotNull(obj);
    }
}