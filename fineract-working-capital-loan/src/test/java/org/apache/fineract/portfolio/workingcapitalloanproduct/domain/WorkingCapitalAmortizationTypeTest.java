package org.apache.fineract.portfolio.workingcapitalloanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalAmortizationTypeTest {

    @Test
    @DisplayName("Test WorkingCapitalAmortizationType enum values")
    void testValues() throws Exception {
        WorkingCapitalAmortizationType[] vals = WorkingCapitalAmortizationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (WorkingCapitalAmortizationType v : vals) {
            assertEquals(v, WorkingCapitalAmortizationType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromString")
    void test_fromString() throws Exception {
        for (WorkingCapitalAmortizationType v : WorkingCapitalAmortizationType.values()) {
            assertNotNull(v.fromString());
        }
    }

    @Test
    @DisplayName("Test isEIR")
    void test_isEIR() throws Exception {
        for (WorkingCapitalAmortizationType v : WorkingCapitalAmortizationType.values()) {
            assertNotNull(v.isEIR());
        }
    }
}