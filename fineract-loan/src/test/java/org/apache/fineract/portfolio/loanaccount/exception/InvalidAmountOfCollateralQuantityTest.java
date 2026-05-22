package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidAmountOfCollateralQuantityTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidAmountOfCollateralQuantity obj = new InvalidAmountOfCollateralQuantity(null);
        assertNotNull(obj);
    }
}