package org.apache.fineract.portfolio.collateral.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralCannotBeDeletedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollateralCannotBeDeletedException obj = new CollateralCannotBeDeletedException(null, null, null);
        assertNotNull(obj);
    }
}