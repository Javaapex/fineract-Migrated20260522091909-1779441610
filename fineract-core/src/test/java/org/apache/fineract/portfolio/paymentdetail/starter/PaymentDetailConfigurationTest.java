package org.apache.fineract.portfolio.paymentdetail.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentDetailConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentDetailConfiguration obj = new PaymentDetailConfiguration();
        assertNotNull(obj);
    }
}