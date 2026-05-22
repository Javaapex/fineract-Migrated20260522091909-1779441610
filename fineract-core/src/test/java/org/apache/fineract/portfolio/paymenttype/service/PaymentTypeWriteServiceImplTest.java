package org.apache.fineract.portfolio.paymenttype.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeWriteServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeWriteServiceImpl obj = new PaymentTypeWriteServiceImpl();
        assertNotNull(obj);
    }
}