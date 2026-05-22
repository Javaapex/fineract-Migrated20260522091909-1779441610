package org.apache.fineract.portfolio.loanaccount.domain.reamortization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAmortizationInterestHandlingTypeTest {

    @Test
    @DisplayName("Test LoanReAmortizationInterestHandlingType enum values")
    void testValues() throws Exception {
        LoanReAmortizationInterestHandlingType[] vals = LoanReAmortizationInterestHandlingType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanReAmortizationInterestHandlingType v : vals) {
            assertEquals(v, LoanReAmortizationInterestHandlingType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValuesAsEnumOptionDataList")
    void test_getValuesAsEnumOptionDataList() throws Exception {
        for (LoanReAmortizationInterestHandlingType v : LoanReAmortizationInterestHandlingType.values()) {
            assertNotNull(v.getValuesAsEnumOptionDataList());
        }
    }

    @Test
    @DisplayName("Test asEnumOptionData")
    void test_asEnumOptionData() throws Exception {
        for (LoanReAmortizationInterestHandlingType v : LoanReAmortizationInterestHandlingType.values()) {
            assertNotNull(v.asEnumOptionData());
        }
    }
}