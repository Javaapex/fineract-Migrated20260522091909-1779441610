package org.apache.fineract.portfolio.loanproduct.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidLendingStrategyTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidLendingStrategy obj = new InvalidLendingStrategy(null);
        assertNotNull(obj);
    }
}