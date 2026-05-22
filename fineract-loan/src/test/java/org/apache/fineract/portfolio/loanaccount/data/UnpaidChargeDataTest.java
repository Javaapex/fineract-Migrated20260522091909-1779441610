package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnpaidChargeDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UnpaidChargeData obj = new UnpaidChargeData(1L, "test", java.math.BigDecimal.ONE);
        assertNotNull(obj);
    }
}