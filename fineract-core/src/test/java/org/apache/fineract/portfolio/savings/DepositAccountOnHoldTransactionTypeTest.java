package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountOnHoldTransactionTypeTest {

    @Test
    @DisplayName("Test DepositAccountOnHoldTransactionType enum values")
    void testValues() throws Exception {
        DepositAccountOnHoldTransactionType[] vals = DepositAccountOnHoldTransactionType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DepositAccountOnHoldTransactionType v : vals) {
            assertEquals(v, DepositAccountOnHoldTransactionType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (DepositAccountOnHoldTransactionType v : DepositAccountOnHoldTransactionType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isHold")
    void test_isHold() throws Exception {
        for (DepositAccountOnHoldTransactionType v : DepositAccountOnHoldTransactionType.values()) {
            assertNotNull(v.isHold());
        }
    }

    @Test
    @DisplayName("Test isRelease")
    void test_isRelease() throws Exception {
        for (DepositAccountOnHoldTransactionType v : DepositAccountOnHoldTransactionType.values()) {
            assertNotNull(v.isRelease());
        }
    }
}