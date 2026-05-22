package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductValueConditionTypeTest {

    @Test
    @DisplayName("Test LoanProductValueConditionType enum values")
    void testValues() throws Exception {
        LoanProductValueConditionType[] vals = LoanProductValueConditionType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanProductValueConditionType v : vals) {
            assertEquals(v, LoanProductValueConditionType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (LoanProductValueConditionType v : LoanProductValueConditionType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (LoanProductValueConditionType v : LoanProductValueConditionType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LoanProductValueConditionType v : LoanProductValueConditionType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isValueConditionTypeEqual")
    void test_isValueConditionTypeEqual() throws Exception {
        for (LoanProductValueConditionType v : LoanProductValueConditionType.values()) {
            assertNotNull(v.isValueConditionTypeEqual());
        }
    }

    @Test
    @DisplayName("Test isValueConditionTypeGreaterThan")
    void test_isValueConditionTypeGreaterThan() throws Exception {
        for (LoanProductValueConditionType v : LoanProductValueConditionType.values()) {
            assertNotNull(v.isValueConditionTypeGreaterThan());
        }
    }
}