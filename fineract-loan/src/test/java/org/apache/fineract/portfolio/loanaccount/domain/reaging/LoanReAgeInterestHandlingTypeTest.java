package org.apache.fineract.portfolio.loanaccount.domain.reaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAgeInterestHandlingTypeTest {

    @Test
    @DisplayName("Test LoanReAgeInterestHandlingType enum values")
    void testValues() throws Exception {
        LoanReAgeInterestHandlingType[] vals = LoanReAgeInterestHandlingType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanReAgeInterestHandlingType v : vals) {
            assertEquals(v, LoanReAgeInterestHandlingType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValuesAsEnumOptionDataList")
    void test_getValuesAsEnumOptionDataList() throws Exception {
        for (LoanReAgeInterestHandlingType v : LoanReAgeInterestHandlingType.values()) {
            assertNotNull(v.getValuesAsEnumOptionDataList());
        }
    }

    @Test
    @DisplayName("Test asEnumOptionData")
    void test_asEnumOptionData() throws Exception {
        for (LoanReAgeInterestHandlingType v : LoanReAgeInterestHandlingType.values()) {
            assertNotNull(v.asEnumOptionData());
        }
    }
}