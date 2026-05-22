package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOverAppliedCalculationTypeTest {

    @Test
    @DisplayName("Test LoanOverAppliedCalculationType enum values")
    void testValues() throws Exception {
        LoanOverAppliedCalculationType[] vals = LoanOverAppliedCalculationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanOverAppliedCalculationType v : vals) {
            assertEquals(v, LoanOverAppliedCalculationType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValuesAsEnumOptionDataList")
    void test_getValuesAsEnumOptionDataList() throws Exception {
        for (LoanOverAppliedCalculationType v : LoanOverAppliedCalculationType.values()) {
            assertNotNull(v.getValuesAsEnumOptionDataList());
        }
    }

    @Test
    @DisplayName("Test asEnumOptionData")
    void test_asEnumOptionData() throws Exception {
        for (LoanOverAppliedCalculationType v : LoanOverAppliedCalculationType.values()) {
            assertNotNull(v.asEnumOptionData());
        }
    }

    @Test
    @DisplayName("Test isFlat")
    void test_isFlat() throws Exception {
        for (LoanOverAppliedCalculationType v : LoanOverAppliedCalculationType.values()) {
            assertNotNull(v.isFlat());
        }
    }

    @Test
    @DisplayName("Test isPercentage")
    void test_isPercentage() throws Exception {
        for (LoanOverAppliedCalculationType v : LoanOverAppliedCalculationType.values()) {
            assertNotNull(v.isPercentage());
        }
    }
}