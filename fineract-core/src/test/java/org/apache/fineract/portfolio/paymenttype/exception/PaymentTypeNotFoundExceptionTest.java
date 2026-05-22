package org.apache.fineract.portfolio.paymenttype.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PaymentTypeNotFoundException obj = new PaymentTypeNotFoundException(null);
        assertNotNull(obj);
    }
}