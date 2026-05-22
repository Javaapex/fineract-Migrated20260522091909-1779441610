package org.apache.fineract.portfolio.common.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ConditionTypeTest {

    @Test
    @DisplayName("Test ConditionType enum values")
    void testValues() throws Exception {
        ConditionType[] vals = ConditionType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ConditionType v : vals) {
            assertEquals(v, ConditionType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (ConditionType v : ConditionType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (ConditionType v : ConditionType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ConditionType v : ConditionType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ConditionType v : ConditionType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (ConditionType v : ConditionType.values()) {
            assertNotNull(v.integerValues());
        }
    }
}