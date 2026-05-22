package org.apache.fineract.portfolio.collateral.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralCannotBeUpdatedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollateralCannotBeUpdatedException obj = new CollateralCannotBeUpdatedException(null, null);
        assertNotNull(obj);
    }
}