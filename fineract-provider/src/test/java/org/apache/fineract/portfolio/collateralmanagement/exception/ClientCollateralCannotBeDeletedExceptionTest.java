package org.apache.fineract.portfolio.collateralmanagement.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralCannotBeDeletedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientCollateralCannotBeDeletedException obj = new ClientCollateralCannotBeDeletedException(null, null);
        assertNotNull(obj);
    }
}