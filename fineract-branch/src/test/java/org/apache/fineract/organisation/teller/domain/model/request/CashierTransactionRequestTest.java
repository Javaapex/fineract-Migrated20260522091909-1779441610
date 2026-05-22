package org.apache.fineract.organisation.teller.domain.model.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashierTransactionRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CashierTransactionRequest obj = new CashierTransactionRequest();
        assertNotNull(obj);
    }
}