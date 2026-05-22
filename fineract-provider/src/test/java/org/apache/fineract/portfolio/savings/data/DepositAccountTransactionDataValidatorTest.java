package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountTransactionDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DepositAccountTransactionDataValidator obj = new DepositAccountTransactionDataValidator(null);
        assertNotNull(obj);
    }
}