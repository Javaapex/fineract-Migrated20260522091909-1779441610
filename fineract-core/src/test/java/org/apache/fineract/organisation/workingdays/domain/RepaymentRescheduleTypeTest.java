package org.apache.fineract.organisation.workingdays.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RepaymentRescheduleTypeTest {

    @Test
    @DisplayName("Test RepaymentRescheduleType enum values")
    void testValues() throws Exception {
        RepaymentRescheduleType[] vals = RepaymentRescheduleType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (RepaymentRescheduleType v : vals) {
            assertEquals(v, RepaymentRescheduleType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test isMoveToNextRepaymentDay")
    void test_isMoveToNextRepaymentDay() throws Exception {
        for (RepaymentRescheduleType v : RepaymentRescheduleType.values()) {
            assertNotNull(v.isMoveToNextRepaymentDay());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (RepaymentRescheduleType v : RepaymentRescheduleType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getMinValue")
    void test_getMinValue() throws Exception {
        for (RepaymentRescheduleType v : RepaymentRescheduleType.values()) {
            assertNotNull(v.getMinValue());
        }
    }

    @Test
    @DisplayName("Test getMaxValue")
    void test_getMaxValue() throws Exception {
        for (RepaymentRescheduleType v : RepaymentRescheduleType.values()) {
            assertNotNull(v.getMaxValue());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (RepaymentRescheduleType v : RepaymentRescheduleType.values()) {
            assertNotNull(v.toString());
        }
    }
}