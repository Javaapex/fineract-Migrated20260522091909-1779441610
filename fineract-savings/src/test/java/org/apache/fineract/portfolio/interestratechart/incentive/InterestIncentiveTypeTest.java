package org.apache.fineract.portfolio.interestratechart.incentive;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestIncentiveTypeTest {

    @Test
    @DisplayName("Test InterestIncentiveType enum values")
    void testValues() throws Exception {
        InterestIncentiveType[] vals = InterestIncentiveType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InterestIncentiveType v : vals) {
            assertEquals(v, InterestIncentiveType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (InterestIncentiveType v : InterestIncentiveType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (InterestIncentiveType v : InterestIncentiveType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (InterestIncentiveType v : InterestIncentiveType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (InterestIncentiveType v : InterestIncentiveType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (InterestIncentiveType v : InterestIncentiveType.values()) {
            assertNotNull(v.integerValues());
        }
    }
}