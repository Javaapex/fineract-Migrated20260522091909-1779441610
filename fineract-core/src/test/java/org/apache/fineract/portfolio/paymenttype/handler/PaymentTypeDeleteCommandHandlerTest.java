package org.apache.fineract.portfolio.paymenttype.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeDeleteCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeDeleteCommandHandler obj = new PaymentTypeDeleteCommandHandler();
        assertNotNull(obj);
    }
}