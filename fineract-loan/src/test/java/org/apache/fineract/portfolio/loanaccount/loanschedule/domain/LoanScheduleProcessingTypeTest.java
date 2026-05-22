package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleProcessingTypeTest {

    @Test
    @DisplayName("Test LoanScheduleProcessingType enum values")
    void testValues() throws Exception {
        LoanScheduleProcessingType[] vals = LoanScheduleProcessingType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanScheduleProcessingType v : vals) {
            assertEquals(v, LoanScheduleProcessingType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValuesAsEnumOptionDataList")
    void test_getValuesAsEnumOptionDataList() throws Exception {
        for (LoanScheduleProcessingType v : LoanScheduleProcessingType.values()) {
            assertNotNull(v.getValuesAsEnumOptionDataList());
        }
    }

    @Test
    @DisplayName("Test asEnumOptionData")
    void test_asEnumOptionData() throws Exception {
        for (LoanScheduleProcessingType v : LoanScheduleProcessingType.values()) {
            assertNotNull(v.asEnumOptionData());
        }
    }

    @Test
    @DisplayName("Test isHorizontal")
    void test_isHorizontal() throws Exception {
        for (LoanScheduleProcessingType v : LoanScheduleProcessingType.values()) {
            assertNotNull(v.isHorizontal());
        }
    }

    @Test
    @DisplayName("Test isVertical")
    void test_isVertical() throws Exception {
        for (LoanScheduleProcessingType v : LoanScheduleProcessingType.values()) {
            assertNotNull(v.isVertical());
        }
    }
}