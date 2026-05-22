package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsInterestCalculationTypeTest {

    @Test
    @DisplayName("Test SavingsInterestCalculationType enum values")
    void testValues() throws Exception {
        SavingsInterestCalculationType[] vals = SavingsInterestCalculationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsInterestCalculationType v : vals) {
            assertEquals(v, SavingsInterestCalculationType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (SavingsInterestCalculationType v : SavingsInterestCalculationType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (SavingsInterestCalculationType v : SavingsInterestCalculationType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (SavingsInterestCalculationType v : SavingsInterestCalculationType.values()) {
            assertNotNull(v.integerValues());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SavingsInterestCalculationType v : SavingsInterestCalculationType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}