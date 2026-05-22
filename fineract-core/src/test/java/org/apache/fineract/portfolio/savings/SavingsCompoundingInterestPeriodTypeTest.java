package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsCompoundingInterestPeriodTypeTest {

    @Test
    @DisplayName("Test SavingsCompoundingInterestPeriodType enum values")
    void testValues() throws Exception {
        SavingsCompoundingInterestPeriodType[] vals = SavingsCompoundingInterestPeriodType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsCompoundingInterestPeriodType v : vals) {
            assertEquals(v, SavingsCompoundingInterestPeriodType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (SavingsCompoundingInterestPeriodType v : SavingsCompoundingInterestPeriodType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (SavingsCompoundingInterestPeriodType v : SavingsCompoundingInterestPeriodType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (SavingsCompoundingInterestPeriodType v : SavingsCompoundingInterestPeriodType.values()) {
            assertNotNull(v.integerValues());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SavingsCompoundingInterestPeriodType v : SavingsCompoundingInterestPeriodType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}