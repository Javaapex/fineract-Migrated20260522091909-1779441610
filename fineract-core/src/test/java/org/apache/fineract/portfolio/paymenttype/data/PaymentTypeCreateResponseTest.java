package org.apache.fineract.portfolio.paymenttype.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeCreateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeCreateResponse obj = new PaymentTypeCreateResponse();
        assertNotNull(obj);
    }
}