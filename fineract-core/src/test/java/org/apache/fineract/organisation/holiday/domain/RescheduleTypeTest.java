package org.apache.fineract.organisation.holiday.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RescheduleTypeTest {

    @Test
    @DisplayName("Test RescheduleType enum values")
    void testValues() throws Exception {
        RescheduleType[] vals = RescheduleType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (RescheduleType v : vals) {
            assertEquals(v, RescheduleType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (RescheduleType v : RescheduleType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isRescheduleToSpecificDate")
    void test_isRescheduleToSpecificDate() throws Exception {
        for (RescheduleType v : RescheduleType.values()) {
            assertNotNull(v.isRescheduleToSpecificDate());
        }
    }

    @Test
    @DisplayName("Test isResheduleToNextRepaymentDate")
    void test_isResheduleToNextRepaymentDate() throws Exception {
        for (RescheduleType v : RescheduleType.values()) {
            assertNotNull(v.isResheduleToNextRepaymentDate());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (RescheduleType v : RescheduleType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (RescheduleType v : RescheduleType.values()) {
            assertNotNull(v.getCode());
        }
    }
}