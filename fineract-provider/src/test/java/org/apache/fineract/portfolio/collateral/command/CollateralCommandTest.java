package org.apache.fineract.portfolio.collateral.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollateralCommand obj = new CollateralCommand(null, null, null);
        assertNotNull(obj);
        obj.getCollateralTypeId();
        obj.getValue();
        obj.getDescription();
    }
}