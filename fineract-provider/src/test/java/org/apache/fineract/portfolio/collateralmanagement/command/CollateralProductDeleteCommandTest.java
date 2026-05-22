package org.apache.fineract.portfolio.collateralmanagement.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralProductDeleteCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralProductDeleteCommand obj = new CollateralProductDeleteCommand();
        assertNotNull(obj);
    }
}