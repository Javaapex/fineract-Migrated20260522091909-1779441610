package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsPostingInterestPeriodTypeTest {

    @Test
    @DisplayName("Test SavingsPostingInterestPeriodType enum values")
    void testValues() throws Exception {
        SavingsPostingInterestPeriodType[] vals = SavingsPostingInterestPeriodType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsPostingInterestPeriodType v : vals) {
            assertEquals(v, SavingsPostingInterestPeriodType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (SavingsPostingInterestPeriodType v : SavingsPostingInterestPeriodType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (SavingsPostingInterestPeriodType v : SavingsPostingInterestPeriodType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (SavingsPostingInterestPeriodType v : SavingsPostingInterestPeriodType.values()) {
            assertNotNull(v.integerValues());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SavingsPostingInterestPeriodType v : SavingsPostingInterestPeriodType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}