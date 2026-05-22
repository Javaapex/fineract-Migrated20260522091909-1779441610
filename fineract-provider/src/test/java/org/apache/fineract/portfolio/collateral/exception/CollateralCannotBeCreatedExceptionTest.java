package org.apache.fineract.portfolio.collateral.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralCannotBeCreatedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollateralCannotBeCreatedException obj = new CollateralCannotBeCreatedException(null, null);
        assertNotNull(obj);
    }
}