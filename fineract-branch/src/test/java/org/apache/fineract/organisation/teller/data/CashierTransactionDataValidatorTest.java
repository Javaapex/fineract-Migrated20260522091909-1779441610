package org.apache.fineract.organisation.teller.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashierTransactionDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CashierTransactionDataValidator obj = new CashierTransactionDataValidator(null, null);
        assertNotNull(obj);
    }
}