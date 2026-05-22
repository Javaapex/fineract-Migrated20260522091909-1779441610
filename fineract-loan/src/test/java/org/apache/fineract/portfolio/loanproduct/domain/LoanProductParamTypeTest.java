package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductParamTypeTest {

    @Test
    @DisplayName("Test LoanProductParamType enum values")
    void testValues() throws Exception {
        LoanProductParamType[] vals = LoanProductParamType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanProductParamType v : vals) {
            assertEquals(v, LoanProductParamType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (LoanProductParamType v : LoanProductParamType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (LoanProductParamType v : LoanProductParamType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LoanProductParamType v : LoanProductParamType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isParamTypePrincipal")
    void test_isParamTypePrincipal() throws Exception {
        for (LoanProductParamType v : LoanProductParamType.values()) {
            assertNotNull(v.isParamTypePrincipal());
        }
    }

    @Test
    @DisplayName("Test isParamTypeInterestTate")
    void test_isParamTypeInterestTate() throws Exception {
        for (LoanProductParamType v : LoanProductParamType.values()) {
            assertNotNull(v.isParamTypeInterestTate());
        }
    }
}