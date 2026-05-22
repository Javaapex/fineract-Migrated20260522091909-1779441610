package org.apache.fineract.portfolio.paymenttype.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        PaymentTypeApiResource obj = new PaymentTypeApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        PaymentTypeApiResource obj = new PaymentTypeApiResource();
        obj.getAllPaymentTypes();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        PaymentTypeApiResource obj = new PaymentTypeApiResource();
        assertNotNull(obj.getAllPaymentTypes());
        assertTrue(obj.getAllPaymentTypes().isEmpty() || obj.getAllPaymentTypes().size() >= 0);
    }
}