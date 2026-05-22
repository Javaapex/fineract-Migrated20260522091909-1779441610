package org.apache.fineract.portfolio.collateral.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollateralNotFoundException obj = new CollateralNotFoundException(null, null);
        assertNotNull(obj);
    }
}