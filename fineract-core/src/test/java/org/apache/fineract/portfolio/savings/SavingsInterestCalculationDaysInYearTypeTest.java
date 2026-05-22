package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsInterestCalculationDaysInYearTypeTest {

    @Test
    @DisplayName("Test SavingsInterestCalculationDaysInYearType enum values")
    void testValues() throws Exception {
        SavingsInterestCalculationDaysInYearType[] vals = SavingsInterestCalculationDaysInYearType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsInterestCalculationDaysInYearType v : vals) {
            assertEquals(v, SavingsInterestCalculationDaysInYearType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (SavingsInterestCalculationDaysInYearType v : SavingsInterestCalculationDaysInYearType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (SavingsInterestCalculationDaysInYearType v : SavingsInterestCalculationDaysInYearType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (SavingsInterestCalculationDaysInYearType v : SavingsInterestCalculationDaysInYearType.values()) {
            assertNotNull(v.integerValues());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SavingsInterestCalculationDaysInYearType v : SavingsInterestCalculationDaysInYearType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}