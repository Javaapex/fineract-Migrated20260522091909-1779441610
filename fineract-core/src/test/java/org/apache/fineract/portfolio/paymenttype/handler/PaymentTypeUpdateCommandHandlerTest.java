package org.apache.fineract.portfolio.paymenttype.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeUpdateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeUpdateCommandHandler obj = new PaymentTypeUpdateCommandHandler();
        assertNotNull(obj);
    }
}