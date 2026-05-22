package org.apache.fineract.portfolio.paymentdetail.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentDetailDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentDetailData obj = new PaymentDetailData();
        assertNotNull(obj);
    }
}