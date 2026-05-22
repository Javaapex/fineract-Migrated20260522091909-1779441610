package org.apache.fineract.portfolio.charge.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeNotFoundExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanChargeNotFoundException obj = new LoanChargeNotFoundException();
        assertNotNull(obj);
    }
}