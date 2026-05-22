package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargePaidByDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanChargePaidByData obj = new LoanChargePaidByData(1L, java.math.BigDecimal.ONE, 1, 1L, 1L, "test");
        assertNotNull(obj);
    }
}