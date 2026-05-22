package org.apache.fineract.portfolio.paymenttype.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeReadServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeReadServiceImpl obj = new PaymentTypeReadServiceImpl();
        assertNotNull(obj);
    }
}