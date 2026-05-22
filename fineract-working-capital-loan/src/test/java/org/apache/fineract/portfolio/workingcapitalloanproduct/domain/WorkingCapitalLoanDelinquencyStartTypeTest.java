package org.apache.fineract.portfolio.workingcapitalloanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDelinquencyStartTypeTest {

    @Test
    @DisplayName("Test WorkingCapitalLoanDelinquencyStartType enum values")
    void testValues() throws Exception {
        WorkingCapitalLoanDelinquencyStartType[] vals = WorkingCapitalLoanDelinquencyStartType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (WorkingCapitalLoanDelinquencyStartType v : vals) {
            assertEquals(v, WorkingCapitalLoanDelinquencyStartType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromString")
    void test_fromString() throws Exception {
        for (WorkingCapitalLoanDelinquencyStartType v : WorkingCapitalLoanDelinquencyStartType.values()) {
            assertNotNull(v.fromString());
        }
    }

    @Test
    @DisplayName("Test toStringEnumOptionData")
    void test_toStringEnumOptionData() throws Exception {
        for (WorkingCapitalLoanDelinquencyStartType v : WorkingCapitalLoanDelinquencyStartType.values()) {
            assertNotNull(v.toStringEnumOptionData());
        }
    }
}