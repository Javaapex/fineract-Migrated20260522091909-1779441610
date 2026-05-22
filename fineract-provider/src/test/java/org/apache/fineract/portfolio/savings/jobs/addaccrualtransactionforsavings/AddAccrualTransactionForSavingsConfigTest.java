package org.apache.fineract.portfolio.savings.jobs.addaccrualtransactionforsavings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddAccrualTransactionForSavingsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AddAccrualTransactionForSavingsConfig obj = new AddAccrualTransactionForSavingsConfig();
        assertNotNull(obj);
    }
}