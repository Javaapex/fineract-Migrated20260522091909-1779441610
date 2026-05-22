package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositTypeTest {

    @Test
    @DisplayName("Test RecurringDepositType enum values")
    void testValues() throws Exception {
        RecurringDepositType[] vals = RecurringDepositType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (RecurringDepositType v : vals) {
            assertEquals(v, RecurringDepositType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (RecurringDepositType v : RecurringDepositType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (RecurringDepositType v : RecurringDepositType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (RecurringDepositType v : RecurringDepositType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (RecurringDepositType v : RecurringDepositType.values()) {
            assertNotNull(v.integerValues());
        }
    }
}