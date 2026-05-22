package org.apache.fineract.portfolio.workingcapitalloanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalBreachAmountCalculationTypeTest {

    @Test
    @DisplayName("Test WorkingCapitalBreachAmountCalculationType enum values")
    void testValues() throws Exception {
        WorkingCapitalBreachAmountCalculationType[] vals = WorkingCapitalBreachAmountCalculationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (WorkingCapitalBreachAmountCalculationType v : vals) {
            assertEquals(v, WorkingCapitalBreachAmountCalculationType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test toStringEnumOptions")
    void test_toStringEnumOptions() throws Exception {
        for (WorkingCapitalBreachAmountCalculationType v : WorkingCapitalBreachAmountCalculationType.values()) {
            assertNotNull(v.toStringEnumOptions());
        }
    }

    @Test
    @DisplayName("Test toData")
    void test_toData() throws Exception {
        for (WorkingCapitalBreachAmountCalculationType v : WorkingCapitalBreachAmountCalculationType.values()) {
            assertNotNull(v.toData());
        }
    }
}