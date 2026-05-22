package org.apache.fineract.portfolio.charge.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountChargeCannotBeWaivedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountChargeCannotBeWaivedException obj = new SavingsAccountChargeCannotBeWaivedException(null, null);
        assertNotNull(obj);
    }
}