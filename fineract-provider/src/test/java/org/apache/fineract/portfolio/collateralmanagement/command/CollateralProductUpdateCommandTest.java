package org.apache.fineract.portfolio.collateralmanagement.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralProductUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralProductUpdateCommand obj = new CollateralProductUpdateCommand();
        assertNotNull(obj);
    }
}