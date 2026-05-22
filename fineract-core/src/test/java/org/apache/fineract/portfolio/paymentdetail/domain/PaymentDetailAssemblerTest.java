package org.apache.fineract.portfolio.paymentdetail.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentDetailAssemblerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PaymentDetailAssembler obj = new PaymentDetailAssembler(null, null);
        assertNotNull(obj);
    }
}