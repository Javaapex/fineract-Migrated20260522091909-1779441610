package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleTypeTest {

    @Test
    @DisplayName("Test LoanScheduleType enum values")
    void testValues() throws Exception {
        LoanScheduleType[] vals = LoanScheduleType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanScheduleType v : vals) {
            assertEquals(v, LoanScheduleType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValuesAsEnumOptionDataList")
    void test_getValuesAsEnumOptionDataList() throws Exception {
        for (LoanScheduleType v : LoanScheduleType.values()) {
            assertNotNull(v.getValuesAsEnumOptionDataList());
        }
    }

    @Test
    @DisplayName("Test asEnumOptionData")
    void test_asEnumOptionData() throws Exception {
        for (LoanScheduleType v : LoanScheduleType.values()) {
            assertNotNull(v.asEnumOptionData());
        }
    }

    @Test
    @DisplayName("Test fromEnumOptionData")
    void test_fromEnumOptionData() throws Exception {
        for (LoanScheduleType v : LoanScheduleType.values()) {
            assertNotNull(v.fromEnumOptionData());
        }
    }
}