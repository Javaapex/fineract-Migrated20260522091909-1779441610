package org.apache.fineract.portfolio.paymenttype.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeCreateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeCreateRequest obj = new PaymentTypeCreateRequest();
        assertNotNull(obj);
    }
}