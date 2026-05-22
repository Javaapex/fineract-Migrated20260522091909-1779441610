package org.apache.fineract.portfolio.paymenttype.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeConfiguration obj = new PaymentTypeConfiguration();
        assertNotNull(obj);
    }
}