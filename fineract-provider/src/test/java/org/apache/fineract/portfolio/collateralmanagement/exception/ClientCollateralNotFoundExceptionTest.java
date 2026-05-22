package org.apache.fineract.portfolio.collateralmanagement.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientCollateralNotFoundException obj = new ClientCollateralNotFoundException(null);
        assertNotNull(obj);
    }
}