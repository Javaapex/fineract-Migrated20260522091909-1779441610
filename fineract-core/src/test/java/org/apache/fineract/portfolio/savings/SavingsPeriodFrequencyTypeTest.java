package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsPeriodFrequencyTypeTest {

    @Test
    @DisplayName("Test SavingsPeriodFrequencyType enum values")
    void testValues() throws Exception {
        SavingsPeriodFrequencyType[] vals = SavingsPeriodFrequencyType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsPeriodFrequencyType v : vals) {
            assertEquals(v, SavingsPeriodFrequencyType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (SavingsPeriodFrequencyType v : SavingsPeriodFrequencyType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (SavingsPeriodFrequencyType v : SavingsPeriodFrequencyType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SavingsPeriodFrequencyType v : SavingsPeriodFrequencyType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (SavingsPeriodFrequencyType v : SavingsPeriodFrequencyType.values()) {
            assertNotNull(v.integerValues());
        }
    }
}