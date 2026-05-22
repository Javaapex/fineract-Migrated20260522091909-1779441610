package org.apache.fineract.portfolio.paymenttype.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeDeleteCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeDeleteCommand obj = new PaymentTypeDeleteCommand();
        assertNotNull(obj);
    }
}