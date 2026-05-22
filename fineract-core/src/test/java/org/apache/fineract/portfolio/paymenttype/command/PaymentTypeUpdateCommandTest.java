package org.apache.fineract.portfolio.paymenttype.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeUpdateCommand obj = new PaymentTypeUpdateCommand();
        assertNotNull(obj);
    }
}