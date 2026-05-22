package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DepositAccountData obj = new DepositAccountData(1L, 1L, 1L, null, null, null, null, 1, null, "test", null);
        assertNotNull(obj);
        obj.hashCode();
    }
}