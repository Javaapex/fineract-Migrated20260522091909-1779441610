package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsWithdrawalFeesTypeTest {

    @Test
    @DisplayName("Test SavingsWithdrawalFeesType enum values")
    void testValues() throws Exception {
        SavingsWithdrawalFeesType[] vals = SavingsWithdrawalFeesType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsWithdrawalFeesType v : vals) {
            assertEquals(v, SavingsWithdrawalFeesType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (SavingsWithdrawalFeesType v : SavingsWithdrawalFeesType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (SavingsWithdrawalFeesType v : SavingsWithdrawalFeesType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (SavingsWithdrawalFeesType v : SavingsWithdrawalFeesType.values()) {
            assertNotNull(v.integerValues());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SavingsWithdrawalFeesType v : SavingsWithdrawalFeesType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}