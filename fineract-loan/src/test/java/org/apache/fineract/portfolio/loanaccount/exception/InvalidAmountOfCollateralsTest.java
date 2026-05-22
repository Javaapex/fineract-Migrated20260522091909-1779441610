package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidAmountOfCollateralsTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidAmountOfCollaterals obj = new InvalidAmountOfCollaterals(null);
        assertNotNull(obj);
    }
}