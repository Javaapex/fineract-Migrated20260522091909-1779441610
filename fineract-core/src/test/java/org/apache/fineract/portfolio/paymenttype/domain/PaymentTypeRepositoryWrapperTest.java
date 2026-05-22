package org.apache.fineract.portfolio.paymenttype.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeRepositoryWrapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeRepositoryWrapper obj = new PaymentTypeRepositoryWrapper();
        assertNotNull(obj);
    }
}