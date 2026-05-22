package org.apache.fineract.portfolio.interestratechart.incentive;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestIncentiveEntityTypeTest {

    @Test
    @DisplayName("Test InterestIncentiveEntityType enum values")
    void testValues() throws Exception {
        InterestIncentiveEntityType[] vals = InterestIncentiveEntityType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InterestIncentiveEntityType v : vals) {
            assertEquals(v, InterestIncentiveEntityType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (InterestIncentiveEntityType v : InterestIncentiveEntityType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (InterestIncentiveEntityType v : InterestIncentiveEntityType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (InterestIncentiveEntityType v : InterestIncentiveEntityType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (InterestIncentiveEntityType v : InterestIncentiveEntityType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (InterestIncentiveEntityType v : InterestIncentiveEntityType.values()) {
            assertNotNull(v.integerValues());
        }
    }
}