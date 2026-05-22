package org.apache.fineract.portfolio.workingcapitalloan.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanPeriodFrequencyTypeTest {

    @Test
    @DisplayName("Test WorkingCapitalLoanPeriodFrequencyType enum values")
    void testValues() throws Exception {
        WorkingCapitalLoanPeriodFrequencyType[] vals = WorkingCapitalLoanPeriodFrequencyType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (WorkingCapitalLoanPeriodFrequencyType v : vals) {
            assertEquals(v, WorkingCapitalLoanPeriodFrequencyType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromString")
    void test_fromString() throws Exception {
        for (WorkingCapitalLoanPeriodFrequencyType v : WorkingCapitalLoanPeriodFrequencyType.values()) {
            assertNotNull(v.fromString());
        }
    }

    @Test
    @DisplayName("Test toStringEnumOptionData")
    void test_toStringEnumOptionData() throws Exception {
        for (WorkingCapitalLoanPeriodFrequencyType v : WorkingCapitalLoanPeriodFrequencyType.values()) {
            assertNotNull(v.toStringEnumOptionData());
        }
    }
}