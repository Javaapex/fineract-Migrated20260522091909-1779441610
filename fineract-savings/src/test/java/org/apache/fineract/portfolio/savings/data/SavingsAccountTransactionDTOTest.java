package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountTransactionDTO obj = new SavingsAccountTransactionDTO(null, null, java.math.BigDecimal.ONE, null, 1L, null);
        assertNotNull(obj);
        obj.getFormatter();
        obj.getTransactionDate();
        obj.getTransactionAmount();
        obj.getPaymentDetail();
        obj.getSavingsAccountId();
        obj.getAccountType();
    }
}